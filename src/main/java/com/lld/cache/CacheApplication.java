package com.lld.cache;

import com.lld.cache.driver.CacheDriver;
import com.lld.cache.driver.LRUCache;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CacheApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CacheApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		CacheDriver<String, Integer> cache = new LRUCache<>(2);
		cache.add("A", 1);
		cache.add("B", 2);
		cache.get("B");
		cache.add("C", 3);

		cache.print();
	}
}
