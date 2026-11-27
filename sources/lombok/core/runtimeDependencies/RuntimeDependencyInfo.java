package lombok.core.runtimeDependencies;

import java.util.List;

/* JADX INFO: loaded from: Discord.apk:lombok/core/runtimeDependencies/RuntimeDependencyInfo.SCL.lombok */
public interface RuntimeDependencyInfo {
    List<String> getRuntimeDependencies();

    List<String> getRuntimeDependentsDescriptions();
}
