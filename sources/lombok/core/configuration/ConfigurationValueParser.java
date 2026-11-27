package lombok.core.configuration;

/* JADX INFO: loaded from: Discord.apk:lombok/core/configuration/ConfigurationValueParser.SCL.lombok */
interface ConfigurationValueParser {
    String description();

    String exampleValue();

    Object parse(String str);
}
