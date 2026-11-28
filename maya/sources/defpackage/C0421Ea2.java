package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;

/* renamed from: Ea2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0421Ea2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ byte[] R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C0733Ha2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C6216o02 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0421Ea2(byte[] bArr, String str, C0733Ha2 c0733Ha2, String str2, C6216o02 c6216o02, CS cs) {
        super(2, cs);
        this.R = bArr;
        this.S = str;
        this.T = c0733Ha2;
        this.U = str2;
        this.V = c6216o02;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0421Ea2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0421Ea2(this.R, this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:(14:37|38|10|(1:12)(1:36)|13|14|15|16|17|18|19|20|(1:22)|(2:24|25)(1:26))|9|10|(0)(0)|13|14|15|16|17|18|19|20|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0030  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Bitmap decodeByteArray;
        byte[] bArr;
        LX2.c(obj);
        byte[] bArr2 = this.R;
        String str = this.S;
        C0733Ha2 c0733Ha2 = this.T;
        if (bArr2 != null && AbstractC2396Xa2.p(str)) {
            return UG.W(c0733Ha2.a, "story_image", bArr2, null);
        }
        try {
            if (bArr2 != null) {
                try {
                    decodeByteArray = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                } catch (Throwable unused) {
                }
                Bitmap a = C7771uE1.a(C7771uE1.a, c0733Ha2.a, decodeByteArray, this.S, null, this.U, decodeByteArray == null ? EnumC7521tE1.P : EnumC7521tE1.R, this.V, 0.17f, 8);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((a.getWidth() * a.getHeight()) / 4);
                a.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                bArr = byteArrayOutputStream.toByteArray();
                PZ2.s(byteArrayOutputStream, null);
                a.recycle();
                if (decodeByteArray != null) {
                    decodeByteArray.recycle();
                }
                if (bArr == null) {
                    return UG.W(c0733Ha2.a, "story_".concat(AbstractC1564Pa2.p0(24, str)), bArr, null);
                }
                return null;
            }
            a.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
            bArr = byteArrayOutputStream.toByteArray();
            PZ2.s(byteArrayOutputStream, null);
            a.recycle();
            if (decodeByteArray != null) {
            }
            if (bArr == null) {
            }
        } finally {
        }
        decodeByteArray = null;
        Bitmap a2 = C7771uE1.a(C7771uE1.a, c0733Ha2.a, decodeByteArray, this.S, null, this.U, decodeByteArray == null ? EnumC7521tE1.P : EnumC7521tE1.R, this.V, 0.17f, 8);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream((a2.getWidth() * a2.getHeight()) / 4);
    }
}
