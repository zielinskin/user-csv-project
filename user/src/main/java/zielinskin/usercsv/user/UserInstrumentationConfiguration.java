package zielinskin.usercsv.user;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages={"zielinskin.usercsv.user"})
@EnableJpaRepositories(basePackages = {"zielinskin.usercsv.user"})
class UserInstrumentationConfiguration {

    @Bean
    public GroupedOpenApi userDocket() {
        return GroupedOpenApi.builder()
                .group("Users")
                .pathsToMatch("/users/**")
                .build();
    }
}
