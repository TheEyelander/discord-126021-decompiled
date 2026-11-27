package b.f.h.a.b.d;

import android.graphics.Bitmap;
import b.f.h.a.b.BitmapFrameCache;
import com.facebook.common.references.CloseableReference;

/* JADX INFO: renamed from: b.f.h.a.b.d.c, reason: use source file name */
/* JADX INFO: compiled from: KeepLastFrameCache.java */
/* JADX INFO: loaded from: classes.dex */
public class KeepLastFrameCache implements BitmapFrameCache {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CloseableReference<Bitmap> f529b;
    public int a = -1;

    @Override // b.f.h.a.b.BitmapFrameCache
    public synchronized CloseableReference<Bitmap> a(int i, int i2, int i3) {
        CloseableReference<Bitmap> closeableReferenceN;
        try {
            closeableReferenceN = CloseableReference.n(this.f529b);
            g();
        } catch (Throwable th) {
            g();
            throw th;
        }
        return closeableReferenceN;
    }

    @Override // b.f.h.a.b.BitmapFrameCache
    public void b(int i, CloseableReference<Bitmap> closeableReference, int i2) {
    }

    @Override // b.f.h.a.b.BitmapFrameCache
    public synchronized boolean c(int i) {
        return i == this.a && CloseableReference.y(this.f529b);
    }

    @Override // b.f.h.a.b.BitmapFrameCache
    public synchronized void clear() {
        g();
    }

    @Override // b.f.h.a.b.BitmapFrameCache
    public synchronized CloseableReference<Bitmap> d(int i) {
        if (this.a != i) {
            return null;
        }
        return CloseableReference.n(this.f529b);
    }

    @Override // b.f.h.a.b.BitmapFrameCache
    public synchronized void e(int i, CloseableReference<Bitmap> closeableReference, int i2) {
        if (closeableReference == null || this.f529b == null || !closeableReference.u().equals(this.f529b.u())) {
            CloseableReference<Bitmap> closeableReference2 = this.f529b;
            Class<CloseableReference> cls = CloseableReference.j;
            if (closeableReference2 != null) {
                closeableReference2.close();
            }
            this.f529b = CloseableReference.n(closeableReference);
            this.a = i;
        }
    }

    @Override // b.f.h.a.b.BitmapFrameCache
    public synchronized CloseableReference<Bitmap> f(int i) {
        return CloseableReference.n(this.f529b);
    }

    public final synchronized void g() {
        CloseableReference<Bitmap> closeableReference = this.f529b;
        Class<CloseableReference> cls = CloseableReference.j;
        if (closeableReference != null) {
            closeableReference.close();
        }
        this.f529b = null;
        this.a = -1;
    }
}
