package lombok.patcher;

import java.security.ProtectionDomain;

/* JADX INFO: loaded from: Discord.apk:lombok/patcher/Filter.SCL.lombok */
public interface Filter {
    public static final Filter ALWAYS = new AnonymousClass1();

    boolean shouldTransform(ClassLoader classLoader, String str, Class<?> cls, ProtectionDomain protectionDomain, byte[] bArr);

    /* JADX INFO: renamed from: lombok.patcher.Filter$1, reason: invalid class name */
    /* JADX INFO: loaded from: Discord.apk:lombok/patcher/Filter$1.SCL.lombok */
    class AnonymousClass1 implements Filter {
        AnonymousClass1() {
        }

        @Override // lombok.patcher.Filter
        public boolean shouldTransform(ClassLoader loader, String className, Class<?> classBeingRedefined, ProtectionDomain protectionDomain, byte[] classfileBuffer) {
            return true;
        }
    }
}
