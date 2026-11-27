package b.i.c.m.d.k;

import android.util.Log;
import b.d.b.a.outline;
import b.i.c.m.d.Logger3;
import b.i.c.m.d.p.ClsFileOutputStream;
import b.i.c.m.d.p.CodedOutputStream2;
import b.i.c.m.d.s.SettingsController;
import b.i.c.m.d.s.SettingsDataProvider;
import b.i.c.m.d.s.h.Settings2;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes3.dex */
public class d0 implements Callable<Task<Void>> {
    public final /* synthetic */ Date j;
    public final /* synthetic */ Throwable k;
    public final /* synthetic */ Thread l;
    public final /* synthetic */ SettingsDataProvider m;
    public final /* synthetic */ x n;

    public d0(x xVar, Date date, Throwable th, Thread thread, SettingsDataProvider settingsDataProvider) {
        this.n = xVar;
        this.j = date;
        this.k = th;
        this.l = thread;
        this.m = settingsDataProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [b.i.c.m.d.p.c] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Flushable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Flushable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [b.i.c.m.d.k.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.util.concurrent.Callable
    public Task<Void> call() throws Exception {
        ClsFileOutputStream clsFileOutputStream;
        ?? r2;
        long time = this.j.getTime() / 1000;
        ?? I = this.n.i();
        ?? r3 = 0;
        r3 = 0;
        if (I == 0) {
            Logger3.a.d("Tried to write a fatal exception while no session was open.");
            return b.i.a.f.e.o.f.Z(null);
        }
        this.n.k.a();
        SessionReportingCoordinator3 sessionReportingCoordinator3 = this.n.A;
        Throwable th = this.k;
        Thread thread = this.l;
        String strReplaceAll = I.replaceAll("-", "");
        Objects.requireNonNull(sessionReportingCoordinator3);
        outline.o0("Persisting fatal event for session ", strReplaceAll, Logger3.a);
        sessionReportingCoordinator3.a(th, thread, strReplaceAll, "crash", time, true);
        ?? r4 = this.n;
        Thread thread2 = this.l;
        Throwable th2 = this.k;
        Objects.requireNonNull(r4);
        try {
            try {
                clsFileOutputStream = new ClsFileOutputStream(r4.l(), I + "SessionCrash");
                try {
                    I = CodedOutputStream2.i(clsFileOutputStream);
                    try {
                        r4.y(I, thread2, th2, time, "crash", true);
                        r2 = I;
                    } catch (Exception e) {
                        e = e;
                        r2 = I;
                        if (Logger3.a.a(6)) {
                            Log.e("FirebaseCrashlytics", "An error occurred in the fatal exception logger", e);
                            r2 = I;
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    I = 0;
                } catch (Throwable th3) {
                    th = th3;
                    CommonUtils.h(r3, "Failed to flush to session begin file.");
                    CommonUtils.c(clsFileOutputStream, "Failed to close fatal exception file output stream.");
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                r3 = I;
            }
        } catch (Exception e3) {
            e = e3;
            I = 0;
            clsFileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            clsFileOutputStream = null;
        }
        CommonUtils.h(r2, "Failed to flush to session begin file.");
        CommonUtils.c(clsFileOutputStream, "Failed to close fatal exception file output stream.");
        this.n.g(this.j.getTime());
        Settings2 settings2C = ((SettingsController) this.m).c();
        int i = settings2C.b().a;
        Objects.requireNonNull(settings2C.b());
        this.n.f(i, false);
        x.a(this.n);
        x xVar = this.n;
        File fileM = xVar.m();
        File fileK = xVar.k();
        Comparator<File> comparator = x.d;
        FilenameFilter filenameFilter = Utils3.a;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = fileM.listFiles();
        FilenameFilter filenameFilter2 = Utils3.a;
        File[] fileArrListFiles2 = fileK.listFiles(filenameFilter2);
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        if (fileArrListFiles2 == null) {
            fileArrListFiles2 = new File[0];
        }
        arrayList.addAll(Arrays.asList(fileArrListFiles));
        arrayList.addAll(Arrays.asList(fileArrListFiles2));
        int iC = 4 - Utils3.c(arrayList, 4, comparator);
        Utils3.b(xVar.l(), x.f1699b, iC - Utils3.b(xVar.n(), filenameFilter2, iC, comparator), comparator);
        if (!this.n.j.b()) {
            return b.i.a.f.e.o.f.Z(null);
        }
        Executor executor = this.n.m.a;
        return ((SettingsController) this.m).a().r(executor, new c0(this, executor));
    }
}
