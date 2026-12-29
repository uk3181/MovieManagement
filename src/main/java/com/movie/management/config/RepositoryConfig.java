package com.movie.management.config;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan({
	"com.movie.management.repository"
})
public class RepositoryConfig {}