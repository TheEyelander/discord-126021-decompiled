package lombok.patcher;

import java.util.Collection;

/* JADX INFO: loaded from: Discord.apk:lombok/patcher/TargetMatcher.SCL.lombok */
public interface TargetMatcher {
    String describe();

    Collection<String> getAffectedClasses();

    boolean matches(String str, String str2, String str3);
}
