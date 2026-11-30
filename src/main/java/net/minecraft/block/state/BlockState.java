package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.Cartesian;
import net.minecraft.util.MapPopulator;

public class BlockState {
   private static final Joiner COMMA_JOINER = Joiner.on(", ");
   private static final Function<IProperty, String> GET_NAME_FUNC = new Function<IProperty, String>() {
      public String apply(IProperty p_apply_1_) {
         return p_apply_1_ == null?"<NULL>":p_apply_1_.getName();
      }
   };
   private final Block block;
   private final ImmutableList<IProperty> properties;
   private final ImmutableList<IBlockState> validStates;

   public BlockState(Block blockIn, IProperty... properties) {
      this.block = blockIn;
      Arrays.sort(properties, new Comparator<IProperty>() {
         public int compare(IProperty p_compare_1_, IProperty p_compare_2_) {
            return p_compare_1_.getName().compareTo(p_compare_2_.getName());
         }
      });
      this.properties = ImmutableList.copyOf(properties);
      LinkedHashMap linkedhashmap = Maps.newLinkedHashMap();
      ArrayList arraylist = Lists.newArrayList();

      for(List list : Cartesian.cartesianProduct(this.getAllowedValues())) {
         Map map = MapPopulator.createMap(this.properties, list);
         BlockState.StateImplementation blockstate$stateimplementation = new BlockState.StateImplementation(blockIn, ImmutableMap.copyOf(map));
         linkedhashmap.put(map, blockstate$stateimplementation);
         arraylist.add(blockstate$stateimplementation);
      }

      for(BlockState.StateImplementation blockstate$stateimplementation1 : (Iterable<BlockState.StateImplementation>)(Iterable<?>)arraylist) {
         blockstate$stateimplementation1.buildPropertyValueTable(linkedhashmap);
      }

      this.validStates = ImmutableList.copyOf(arraylist);
   }

   public ImmutableList<IBlockState> getValidStates() {
      return this.validStates;
   }

   private List<Iterable<Comparable>> getAllowedValues() {
      ArrayList arraylist = Lists.newArrayList();

      for(int i = 0; i < this.properties.size(); ++i) {
         arraylist.add(((IProperty)this.properties.get(i)).getAllowedValues());
      }

      return arraylist;
   }

   public IBlockState getBaseState() {
      return (IBlockState)this.validStates.get(0);
   }

   public Block getBlock() {
      return this.block;
   }

   public Collection<IProperty> getProperties() {
      return this.properties;
   }

   public String toString() {
      return Objects.toStringHelper(this).add("block", Block.blockRegistry.getNameForObject(this.block)).add("properties", Iterables.transform(this.properties, GET_NAME_FUNC)).toString();
   }

   static class StateImplementation extends BlockStateBase {
      private final Block block;
      private final ImmutableMap<IProperty, Comparable> properties;
      private ImmutableTable<IProperty, Comparable, IBlockState> propertyValueTable;

      private StateImplementation(Block blockIn, ImmutableMap<IProperty, Comparable> propertiesIn) {
         this.block = blockIn;
         this.properties = propertiesIn;
      }

      public Collection<IProperty> getPropertyNames() {
         return Collections.<IProperty>unmodifiableCollection(this.properties.keySet());
      }

      public <T extends Comparable<T>> T getValue(IProperty<T> property) {
         if(!this.properties.containsKey(property)) {
            throw new IllegalArgumentException("Cannot get property " + property + " as it does not exist in " + this.block.getBlockState());
         } else {
            return (T)((Comparable)property.getValueClass().cast(this.properties.get(property)));
         }
      }

      public <T extends Comparable<T>, V extends T> IBlockState withProperty(IProperty<T> property, V value) {
         if(!this.properties.containsKey(property)) {
            throw new IllegalArgumentException("Cannot set property " + property + " as it does not exist in " + this.block.getBlockState());
         } else if(!property.getAllowedValues().contains(value)) {
            throw new IllegalArgumentException("Cannot set property " + property + " to " + value + " on block " + Block.blockRegistry.getNameForObject(this.block) + ", it is not an allowed value");
         } else {
            return (IBlockState)(this.properties.get(property) == value?this:(IBlockState)this.propertyValueTable.get(property, value));
         }
      }

      public ImmutableMap<IProperty, Comparable> getProperties() {
         return this.properties;
      }

      public Block getBlock() {
         return this.block;
      }

      public boolean equals(Object p_equals_1_) {
         return this == p_equals_1_;
      }

      public int hashCode() {
         return this.properties.hashCode();
      }

      public void buildPropertyValueTable(Map<Map<IProperty, Comparable>, BlockState.StateImplementation> map) {
         if(this.propertyValueTable != null) {
            throw new IllegalStateException();
         } else {
            HashBasedTable hashbasedtable = HashBasedTable.create();

            for(IProperty iproperty : this.properties.keySet()) {
               for(Comparable comparable : (Iterable<Comparable>)(Iterable<?>)iproperty.getAllowedValues()) {
                  if(comparable != this.properties.get(iproperty)) {
                     hashbasedtable.put(iproperty, comparable, map.get(this.getPropertiesWithValue(iproperty, comparable)));
                  }
               }
            }

            this.propertyValueTable = ImmutableTable.<IProperty, Comparable, IBlockState>copyOf(hashbasedtable);
         }
      }

      private Map<IProperty, Comparable> getPropertiesWithValue(IProperty property, Comparable value) {
         HashMap hashmap = Maps.newHashMap(this.properties);
         hashmap.put(property, value);
         return hashmap;
      }
   }
}
