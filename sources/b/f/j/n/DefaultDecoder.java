package b.f.j.n;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import androidx.exifinterface.media.ExifInterface;
import b.f.d.e.FLog;
import b.f.d.j.LimitedInputStream;
import b.f.d.j.TailAppendingInputStream;
import b.f.i.DefaultImageFormats;
import b.f.i.ImageFormat;
import b.f.j.b.SimpleBitmapReleaser;
import b.f.j.j.EncodedImage2;
import b.f.j.l.BitmapPool;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: renamed from: b.f.j.n.b, reason: use source file name */
/* JADX INFO: compiled from: DefaultDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(11)
public abstract class DefaultDecoder implements PlatformDecoder {
    public static final byte[] a = {-1, ExifInterface.MARKER_EOI};
    public final PreverificationHelper c;

    @VisibleForTesting
    public final Pools.SynchronizedPool<ByteBuffer> d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BitmapPool f603b;

    public DefaultDecoder(BitmapPool bitmapPool, int i, Pools.SynchronizedPool synchronizedPool) {
        this.c = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.f603b = bitmapPool;
        this.d = synchronizedPool;
        for (int i2 = 0; i2 < i; i2++) {
            this.d.release(ByteBuffer.allocate(16384));
        }
    }

    @Override // b.f.j.n.PlatformDecoder
    public CloseableReference<Bitmap> a(EncodedImage2 encodedImage2, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsE = e(encodedImage2, config);
        boolean z2 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            InputStream inputStreamE = encodedImage2.e();
            Objects.requireNonNull(inputStreamE);
            return c(inputStreamE, optionsE, rect, colorSpace);
        } catch (RuntimeException e) {
            if (z2) {
                return a(encodedImage2, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    @Override // b.f.j.n.PlatformDecoder
    public CloseableReference<Bitmap> b(EncodedImage2 encodedImage2, Bitmap.Config config, Rect rect, int i, ColorSpace colorSpace) {
        boolean z2;
        ImageFormat imageFormat = encodedImage2.l;
        if ((imageFormat == DefaultImageFormats.a || imageFormat == DefaultImageFormats.l) && encodedImage2.k == null) {
            Objects.requireNonNull(encodedImage2.j);
            PooledByteBuffer pooledByteBufferU = encodedImage2.j.u();
            if (pooledByteBufferU.h(i - 2) == -1 && pooledByteBufferU.h(i - 1) == -39) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = true;
        }
        BitmapFactory.Options optionsE = e(encodedImage2, config);
        InputStream inputStreamE = encodedImage2.e();
        Objects.requireNonNull(inputStreamE);
        if (encodedImage2.n() > i) {
            inputStreamE = new LimitedInputStream(inputStreamE, i);
        }
        if (!z2) {
            inputStreamE = new TailAppendingInputStream(inputStreamE, a);
        }
        boolean z3 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                CloseableReference<Bitmap> closeableReferenceC = c(inputStreamE, optionsE, rect, colorSpace);
                try {
                    inputStreamE.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return closeableReferenceC;
            } catch (Throwable th) {
                try {
                    inputStreamE.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        } catch (RuntimeException e3) {
            if (!z3) {
                throw e3;
            }
            CloseableReference<Bitmap> closeableReferenceB = b(encodedImage2, Bitmap.Config.ARGB_8888, rect, i, colorSpace);
            try {
                inputStreamE.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return closeableReferenceB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.graphics.BitmapRegionDecoder] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.graphics.BitmapRegionDecoder] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.graphics.BitmapRegionDecoder] */
    /* JADX WARN: Type inference failed for: r9v0, types: [b.f.j.n.b] */
    public final CloseableReference<Bitmap> c(InputStream inputStream, BitmapFactory.Options options, Rect rect, ColorSpace colorSpace) {
        ?? r6;
        Bitmap bitmapDecodeRegion;
        PreverificationHelper preverificationHelper;
        int i = options.outWidth;
        int iHeight = options.outHeight;
        ?? NewInstance = i;
        if (rect != null) {
            int iWidth = rect.width() / options.inSampleSize;
            iHeight = rect.height() / options.inSampleSize;
            NewInstance = iWidth;
        }
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = i2 >= 26 && (preverificationHelper = this.c) != null && preverificationHelper.shouldUseHardwareBitmapConfig(options.inPreferredConfig);
        ?? r7 = 0;
        if (rect == null && z2) {
            options.inMutable = false;
            r6 = 0;
        } else {
            if (rect != null && z2) {
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            }
            Bitmap bitmap = this.f603b.get(d(NewInstance, iHeight, options));
            Objects.requireNonNull(bitmap, "BitmapPool.get returned null");
            r6 = bitmap;
        }
        options.inBitmap = r6;
        if (i2 >= 26) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
        ByteBuffer byteBufferAcquire = this.d.acquire();
        if (byteBufferAcquire == null) {
            byteBufferAcquire = ByteBuffer.allocate(16384);
        }
        try {
            try {
                options.inTempStorage = byteBufferAcquire.array();
                if (rect != null) {
                    try {
                        if (r6 != 0) {
                            try {
                                r6.reconfigure(NewInstance, iHeight, options.inPreferredConfig);
                                NewInstance = BitmapRegionDecoder.newInstance(inputStream, true);
                                try {
                                    bitmapDecodeRegion = NewInstance.decodeRegion(rect, options);
                                    NewInstance.recycle();
                                } catch (IOException unused) {
                                    FLog.c(DefaultDecoder.class, "Could not decode region %s, decoding full bitmap instead.", rect);
                                    if (NewInstance != 0) {
                                        NewInstance.recycle();
                                    }
                                    bitmapDecodeRegion = null;
                                }
                            } catch (IOException unused2) {
                                NewInstance = 0;
                            } catch (Throwable th) {
                                th = th;
                                if (r7 != 0) {
                                    r7.recycle();
                                }
                                throw th;
                            }
                        } else {
                            bitmapDecodeRegion = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r7 = NewInstance;
                    }
                } else {
                    bitmapDecodeRegion = null;
                }
                if (bitmapDecodeRegion == null) {
                    bitmapDecodeRegion = BitmapFactory.decodeStream(inputStream, null, options);
                }
                this.d.release(byteBufferAcquire);
                if (r6 == 0 || r6 == bitmapDecodeRegion) {
                    return CloseableReference.D(bitmapDecodeRegion, this.f603b);
                }
                this.f603b.release(r6);
                bitmapDecodeRegion.recycle();
                throw new IllegalStateException();
            } catch (Throwable th3) {
                this.d.release(byteBufferAcquire);
                throw th3;
            }
        } catch (IllegalArgumentException e) {
            if (r6 != 0) {
                this.f603b.release(r6);
            }
            try {
                inputStream.reset();
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
                if (bitmapDecodeStream == null) {
                    throw e;
                }
                CloseableReference<Bitmap> closeableReferenceD = CloseableReference.D(bitmapDecodeStream, SimpleBitmapReleaser.a());
                this.d.release(byteBufferAcquire);
                return closeableReferenceD;
            } catch (IOException unused3) {
                throw e;
            }
        } catch (RuntimeException e2) {
            if (r6 != 0) {
                this.f603b.release(r6);
            }
            throw e2;
        }
    }

    public abstract int d(int i, int i2, BitmapFactory.Options options);

    public static BitmapFactory.Options e(EncodedImage2 encodedImage2, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage2.q;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(encodedImage2.e(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        options.inJustDecodeBounds = false;
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inMutable = true;
        return options;
    }
}
