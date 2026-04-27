package zielinskin.usercsv.dataimport;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import zielinskin.usercsv.api.configuration.UserConfiguration;

@ComponentScan("zielinskin.usercsv.dataimport")
@Import(UserConfiguration.class)
class ImportConfiguration {
}
