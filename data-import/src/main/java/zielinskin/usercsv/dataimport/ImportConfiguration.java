package zielinskin.usercsv.dataimport;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import zielinskin.usercsv.user.configuration.UserConfiguration;

@ComponentScan("zielinskin.usercsv.dataimport")
@Import(UserConfiguration.class)
class ImportConfiguration {
}
