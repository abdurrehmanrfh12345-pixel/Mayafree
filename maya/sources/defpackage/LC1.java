package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageReader;
import android.net.Uri;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.security.crypto.MasterKey;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class LC1 {
    public final Executor a;
    public C9151zl b;
    public C5435kt0 c;
    public C0123Be0 d;
    public C7562tO2 e;
    public C1310Mp0 f;
    public C3160bo0 g;
    public C3180bt0 h;
    public C2566Yr0 i;
    public final C6522pE1 j;
    public final boolean k;

    public LC1(Executor executor) {
        C6522pE1 c6522pE1 = JX.a;
        if (c6522pE1.b(C9052zM0.class) != null) {
            this.a = new ExecutorC3081bU1(executor);
        } else {
            this.a = executor;
        }
        this.j = c6522pE1;
        this.k = c6522pE1.a(C7946uw0.class);
    }

    public final C8651xl a(C8651xl c8651xl, int i) {
        AbstractC9082zT2.h(null, c8651xl.c == 256);
        this.g.getClass();
        byte[] bArr = (byte[]) c8651xl.a;
        try {
            BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            BitmapFactory.Options options = new BitmapFactory.Options();
            Bitmap decodeRegion = newInstance.decodeRegion(c8651xl.e, options);
            Y50 y50 = c8651xl.b;
            Objects.requireNonNull(y50);
            Rect rect = new Rect(0, 0, decodeRegion.getWidth(), decodeRegion.getHeight());
            RectF rectF = AbstractC0373Do2.a;
            Matrix matrix = new Matrix(c8651xl.g);
            matrix.postTranslate(-r3.left, -r3.top);
            Size size = new Size(decodeRegion.getWidth(), decodeRegion.getHeight());
            InterfaceC4197fx interfaceC4197fx = c8651xl.h;
            if (interfaceC4197fx == null) {
                throw new NullPointerException("Null cameraCaptureResult");
            }
            this.e.getClass();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            decodeRegion.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Objects.requireNonNull(y50);
            return new C8651xl(byteArray, y50, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, size, rect, c8651xl.f, matrix, interfaceC4197fx);
        } catch (IOException e) {
            throw new C4182ft0(1, "Failed to decode JPEG.", e);
        }
    }

    public final InterfaceC7188ru0 b(C0046Al c0046Al) {
        MC1 mc1 = c0046Al.a;
        C8651xl c8651xl = (C8651xl) this.c.e(c0046Al);
        if ((c8651xl.c == 35 || this.k) && this.b.c == 256) {
            C8651xl c8651xl2 = (C8651xl) this.d.c(new C5402kl(c8651xl, mc1.d));
            this.i.getClass();
            Size size = c8651xl2.d;
            NM1 nm1 = new NM1(new C4862ib(ImageReader.newInstance(size.getWidth(), size.getHeight(), MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 2)));
            InterfaceC7188ru0 b = ImageProcessingUtil.b(nm1, (byte[]) c8651xl2.a);
            nm1.c();
            Objects.requireNonNull(b);
            Y50 y50 = c8651xl2.b;
            Objects.requireNonNull(y50);
            AbstractC7624te0 abstractC7624te0 = (AbstractC7624te0) b;
            Size size2 = new Size(abstractC7624te0.b(), abstractC7624te0.a());
            abstractC7624te0.h();
            c8651xl = new C8651xl(b, y50, abstractC7624te0.h(), size2, c8651xl2.e, c8651xl2.f, c8651xl2.g, c8651xl2.h);
        }
        this.h.getClass();
        InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) c8651xl.a;
        C8335wU1 c8335wU1 = new C8335wU1(interfaceC7188ru0, c8651xl.d, new C5652ll(interfaceC7188ru0.p().d(), interfaceC7188ru0.p().e(), c8651xl.f, c8651xl.g));
        c8335wU1.d(c8651xl.e);
        return c8335wU1;
    }

    public final C0123Be0 c(C0046Al c0046Al) {
        int length;
        int i;
        byte b;
        int i2 = this.b.c;
        AbstractC9082zT2.d("On-disk capture only support JPEG output format. Output format: " + i2, i2 == 256);
        MC1 mc1 = c0046Al.a;
        C8651xl c8651xl = (C8651xl) this.d.c(new C5402kl((C8651xl) this.c.e(c0046Al), mc1.d));
        if (AbstractC0373Do2.b(c8651xl.e, c8651xl.d)) {
            c8651xl = a(c8651xl, mc1.d);
        }
        C1310Mp0 c1310Mp0 = this.f;
        C1476Oe2 c1476Oe2 = mc1.a;
        Objects.requireNonNull(c1476Oe2);
        c1310Mp0.getClass();
        try {
            File createTempFile = File.createTempFile("CameraX", ".tmp");
            byte[] bArr = (byte[]) c8651xl.a;
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                try {
                    if (JX.a.b(C8016vD0.class) != null) {
                        int i3 = 2;
                        while (i3 + 4 <= bArr.length && (b = bArr[i3]) == -1) {
                            int i4 = i3 + 2;
                            int i5 = ((bArr[i4] & 255) << 8) | (bArr[i3 + 3] & 255);
                            if (b == -1 && bArr[i3 + 1] == -38) {
                                while (true) {
                                    length = i4 + 2;
                                    if (length <= bArr.length) {
                                        if (bArr[i4] == -1 && bArr[i4 + 1] == -39) {
                                            break;
                                        }
                                        i4++;
                                    } else {
                                        length = bArr.length;
                                        break;
                                    }
                                }
                            } else {
                                i3 += i5 + 2;
                            }
                        }
                        length = bArr.length;
                    } else {
                        length = bArr.length;
                    }
                    fileOutputStream.write(bArr, 0, length);
                    fileOutputStream.close();
                    Y50 y50 = c8651xl.b;
                    Objects.requireNonNull(y50);
                    try {
                        C6866qc c6866qc = Y50.b;
                        Y50 y502 = new Y50(new C4988j60(createTempFile.toString()));
                        y50.a(y502);
                        if (y502.b() == 0 && (i = c8651xl.f) != 0) {
                            y502.c(i);
                        }
                        ((C3180bt0) c1476Oe2.R).getClass();
                        y502.d();
                        Uri uri = null;
                        try {
                            try {
                                if (((Uri) c1476Oe2.P) != null && ((ContentResolver) c1476Oe2.O) != null && ((ContentValues) c1476Oe2.Q) != null) {
                                    uri = C1310Mp0.m(createTempFile, c1476Oe2);
                                }
                                createTempFile.delete();
                                return new C0123Be0(uri, 7);
                            } catch (IOException unused) {
                                throw new C4182ft0(1, "Failed to write to OutputStream.", null);
                            }
                        } catch (Throwable th) {
                            createTempFile.delete();
                            throw th;
                        }
                    } catch (IOException e) {
                        throw new C4182ft0(1, "Failed to update Exif data", e);
                    }
                } finally {
                }
            } catch (IOException e2) {
                throw new C4182ft0(1, "Failed to write to temp file", e2);
            }
        } catch (IOException e3) {
            throw new C4182ft0(1, "Failed to create temp file.", e3);
        }
    }
}
