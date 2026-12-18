package ru.crim.greatcloud.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.session.FindByIndexNameSessionRepository;
import org.springframework.session.Session;
import org.springframework.session.data.redis.config.annotation.web.http.EnableRedisIndexedHttpSession;
import org.springframework.session.security.SpringSessionBackedSessionRegistry;


@Configuration
//@EnableRedisIndexedHttpSession
public class SessionConfiguration {

    /*@Bean
    public SpringSessionBackedSessionRegistry<? extends Session>
    sessionRegistry(
            FindByIndexNameSessionRepository<? extends Session> repository) {


        repository.findByPrincipalName("localhost");

        return new SpringSessionBackedSessionRegistry<>(repository);
    }*/
}
