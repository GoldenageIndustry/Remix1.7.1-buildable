package xyz.vladymyr.velix.scripting;

import javax.script.Invocable;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.http.UrlResourceLocator;
import xyz.vladymyr.velix.util.DeferredNamedPairBuilder;
import xyz.vladymyr.velix.util.NamedPair;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public enum ScriptEngineProvider {
   INSTANCE;

   private final String engineName = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("nashorn");
   private static final ScriptEngineProvider[] VALUES = new ScriptEngineProvider[]{INSTANCE};
   private final ScriptEngineManager engineManager = new ScriptEngineManager();
   private static final ManagedMap<String, NamedPair> scriptBindings = ManagedCollectionFactory.createManagedMap();
   private static final NamedPair URL_SCRIPT_PAIR = new DeferredNamedPairBuilder("uis")
      .addPair("mUrl", "Java.type(\"" + UrlResourceLocator.class.getName() + "\")")
      .addListPair("tUrl", RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("return new mUrl(url);"), "url")
      .build();
   private final ScriptEngine scriptEngine = this.engineManager.getEngineByName(this.engineName);
   private ScriptInvoker scriptInvoker;
   private static final NamedPair PLAIN_SCRIPT_PAIR = new DeferredNamedPairBuilder("pls")
      .addListPair("pLn", RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("print(msg);"), "msg")
      .build();

   public ScriptEngineManager getEngineManager() {
      return this.engineManager;
   }

   public void registerScript(NamedPair aiN) throws ScriptException {
      this.scriptEngine.eval(aiN.getSecondName());
      scriptBindings.put(aiN.getFirstName(), aiN);
   }

   public ScriptInvoker getInvoker() {
      if (this.scriptInvoker == null) {
         this.scriptInvoker = new ScriptInvoker((Invocable)this.scriptEngine);
      }

      return this.scriptInvoker;
   }

   public ScriptEngine getEngine() {
      return this.scriptEngine;
   }

   public void initializeDefaultScripts() throws ScriptException {
      this.registerScript(URL_SCRIPT_PAIR);
      this.registerScript(PLAIN_SCRIPT_PAIR);
   }
}
