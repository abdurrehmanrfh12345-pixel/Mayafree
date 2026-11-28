package defpackage;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageReader;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class TO1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ XO T;
    public final /* synthetic */ ImageReader U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ float Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TO1(XO xo, ImageReader imageReader, int i, int i2, int i3, float f, CS cs) {
        super(2, cs);
        this.T = xo;
        this.U = imageReader;
        this.V = i;
        this.W = i2;
        this.X = i3;
        this.Y = f;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TO1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        TO1 to1 = new TO1(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
        to1.S = obj;
        return to1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        while (AbstractC5815mP0.d(interfaceC7329sT)) {
            boolean z = C3678ds2.g.d;
            XO xo = this.T;
            ImageReader imageReader = this.U;
            int i2 = this.V;
            int i3 = this.W;
            int i4 = z ? 45 : this.X;
            xo.getClass();
            Image acquireLatestImage = imageReader.acquireLatestImage();
            byte[] bArr = null;
            if (acquireLatestImage != null) {
                try {
                    Image.Plane plane = acquireLatestImage.getPlanes()[0];
                    int rowStride = ((plane.getRowStride() - (plane.getPixelStride() * i2)) / plane.getPixelStride()) + i2;
                    Bitmap createBitmap = Bitmap.createBitmap(rowStride, i3, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(plane.getBuffer());
                    Bitmap createBitmap2 = rowStride != i2 ? Bitmap.createBitmap(createBitmap, 0, 0, i2, i3) : createBitmap;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createBitmap2.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                    if (createBitmap2 != createBitmap) {
                        createBitmap.recycle();
                    }
                    createBitmap2.recycle();
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    acquireLatestImage.close();
                    throw th;
                }
                acquireLatestImage.close();
            }
            if (bArr != null) {
                XO xo2 = this.T;
                xo2.getClass();
                XO.m = bArr;
                XO.n = System.currentTimeMillis();
                ((InterfaceC0543Ff0) xo2.c).l(bArr);
            } else {
                try {
                    rk1 = ((InterfaceC0439Ef0) this.T.b).a();
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                SK1.a(rk1);
            }
            float f = z ? 0.5f : this.Y;
            this.S = interfaceC7329sT;
            this.R = 1;
            if (AbstractC4040fJ2.d(1000.0f / f, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
