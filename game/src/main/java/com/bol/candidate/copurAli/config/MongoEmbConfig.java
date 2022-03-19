package com.bol.candidate.copurAli.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import de.flapdoodle.embed.mongo.config.MongodConfig;
import de.flapdoodle.embed.mongo.config.Net;
import de.flapdoodle.embed.mongo.distribution.IFeatureAwareVersion;
import de.flapdoodle.embed.mongo.distribution.Version;

import de.flapdoodle.embed.process.runtime.Network;
import de.svenkubiak.embeddedmongodb.EmbeddedMongoDB;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.test.autoconfigure.data.mongo.AutoConfigureDataMongo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@AutoConfigureDataMongo
@Configuration
public class MongoEmbConfig {

    private static final String MONGO_DB_URL = "localhost";
    private static final String MONGO_DB_NAME = "embeded_db";



        @Bean
        public MongoClient mongo() {
            ConnectionString connectionString = new ConnectionString("mongodb://"+MONGO_DB_URL+"/"+MONGO_DB_NAME);
            MongoClientSettings mongoClientSettings = MongoClientSettings.builder()
                    .applyConnectionString(connectionString)
                    .build();

            return MongoClients.create(mongoClientSettings);
        }

         @SneakyThrows
         @Bean
         public MongodConfig mongoConfig() {
             int port = Network.getFreeServerPort();
             IFeatureAwareVersion version = Version.V4_0_12;


             return MongodConfig.builder()
               .version(Version.Main.PRODUCTION)
               .net(new Net(port, Network.localhostIsIPv6()))
                     .version(version)
                     .build();
         }

  /*  private static void runtimeConfig() {
        Command command = Command.MongoD;

        Defaults.runtimeConfigFor(command)
                .artifactStore(Defaults.extractedArtifactStoreFor(command)
                        .withDownloadConfig(Defaults.downloadConfigFor(command).build())
                        .executableNaming(new UserTempNaming()))
                .build();
    }
*/
    @SneakyThrows
        @Bean
              public void mongoStarter()
            {
                int port = Network.getFreeServerPort();
              IFeatureAwareVersion version = Version.V4_0_12;


                EmbeddedMongoDB embeddedMongoDB = EmbeddedMongoDB.create()
                        .withHost(MONGO_DB_URL)
                        .withPort(port)
                        .withVersion(Version.Main.V4_0)
                        .start();



    }
    }

