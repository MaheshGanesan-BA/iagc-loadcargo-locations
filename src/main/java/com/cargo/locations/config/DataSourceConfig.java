package com.cargo.locations.config;

// In your main app, e.g., in a config class under com.cargo.locations.config
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import com.iagcargo.loadcargo.database.config.MultiDataSourceConfig; // adjust package as needed

@Configuration
@Import(MultiDataSourceConfig.class)
public class DataSourceConfig {}