package me.instrumentalityi.__REPO_NAME_LOWER__.paper;

import dev.morphia.Datastore;
import me.instrumentalityi.dataapi.common.DataModule;
import me.instrumentalityi.dataapi.common.data.morphia.MorphiaModule;
import me.instrumentalityi.dataapi.paper.mongo.PaperMongoModuleImpl;
import me.instrumentalityi.steampunklib.common.data.exceptions.DataConfigurationException;
import me.instrumentalityi.steampunklib.common.data.exceptions.DataException;
import me.instrumentalityi.steampunklib.common.modules.Modules;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.plugin.java.JavaPlugin;
import revxrsal.commands.Lamp;
import revxrsal.commands.bukkit.BukkitLamp;
import revxrsal.commands.bukkit.actor.BukkitCommandActor;

public class __REPO_NAME__Plugin extends JavaPlugin {

    private static __REPO_NAME__Plugin INSTANCE;

    private Lamp<BukkitCommandActor> commandHandler;

    @Override
    public void onEnable() {
        INSTANCE = this;

        this.registerDatabases();
        this.registerCommands();
    }

    private void registerDatabases() {
        try {
            ConfigurationSection mongoSection = getConfig().getConfigurationSection("settings.mongo");

            if (mongoSection == null) {
                throw new DataConfigurationException("Invalid mongo configuration section");
            }

            DataModule dataModule = Modules.get(DataModule.class);

            MorphiaModule morphiaModule = PaperMongoModuleImpl.initFromConfig(mongoSection);
            morphiaModule.start();

            Datastore datastore = morphiaModule.getDatastore();
            if(datastore == null) {
                throw new DataException("Datastore not initialized");
            }

            //dataModule.register(Profile.class, morphiaModule, Profile::new);
        } catch (Exception e) {
            e.printStackTrace();

            Bukkit.getPluginManager().disablePlugin(this);
        }
    }

    private void registerCommands() {
        this.commandHandler = BukkitLamp.builder(this).build();
    }
}
