package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayOutputStream;
import org.json.JSONObject;

/* renamed from: ov0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6443ov0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Bitmap R;
    public C7771uE1 S;
    public Context T;
    public Bitmap U;
    public String V;
    public String W;
    public int X;
    public final /* synthetic */ byte[] Y;
    public final /* synthetic */ C1438Nv0 Z;
    public final /* synthetic */ String a0;
    public final /* synthetic */ JSONObject b0;
    public final /* synthetic */ EnumC7521tE1 c0;
    public final /* synthetic */ C6216o02 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6443ov0(byte[] bArr, C1438Nv0 c1438Nv0, String str, JSONObject jSONObject, EnumC7521tE1 enumC7521tE1, C6216o02 c6216o02, CS cs) {
        super(2, cs);
        this.Y = bArr;
        this.Z = c1438Nv0;
        this.a0 = str;
        this.b0 = jSONObject;
        this.c0 = enumC7521tE1;
        this.d0 = c6216o02;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6443ov0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6443ov0(this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Bitmap decodeByteArray;
        C7771uE1 c7771uE1;
        Context context;
        Object P;
        Bitmap bitmap;
        String str;
        String str2;
        byte[] bArr;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.X;
        String str3 = this.a0;
        C1438Nv0 c1438Nv0 = this.Z;
        if (i == 0) {
            LX2.c(obj);
            byte[] bArr2 = this.Y;
            if (bArr2 != null) {
                try {
                    decodeByteArray = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                } catch (Throwable unused) {
                }
                c7771uE1 = C7771uE1.a;
                context = c1438Nv0.a;
                JSONObject jSONObject = this.b0;
                String k = AbstractC8195vw.k("author", jSONObject);
                C0767Hj0 c0767Hj0 = C0767Hj0.h0;
                String optString = jSONObject.optString("handle");
                this.R = decodeByteArray;
                this.S = c7771uE1;
                this.T = context;
                this.U = decodeByteArray;
                this.V = str3;
                this.W = k;
                this.X = 1;
                P = c0767Hj0.P(this, c1438Nv0.a, optString);
                if (P != enumC7579tT) {
                    return enumC7579tT;
                }
                bitmap = decodeByteArray;
                str = k;
                str2 = str3;
            }
            decodeByteArray = null;
            c7771uE1 = C7771uE1.a;
            context = c1438Nv0.a;
            JSONObject jSONObject2 = this.b0;
            String k2 = AbstractC8195vw.k("author", jSONObject2);
            C0767Hj0 c0767Hj02 = C0767Hj0.h0;
            String optString2 = jSONObject2.optString("handle");
            this.R = decodeByteArray;
            this.S = c7771uE1;
            this.T = context;
            this.U = decodeByteArray;
            this.V = str3;
            this.W = k2;
            this.X = 1;
            P = c0767Hj02.P(this, c1438Nv0.a, optString2);
            if (P != enumC7579tT) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = this.W;
            String str5 = this.V;
            Bitmap bitmap2 = this.U;
            context = this.T;
            c7771uE1 = this.S;
            Bitmap bitmap3 = this.R;
            LX2.c(obj);
            str = str4;
            str2 = str5;
            decodeByteArray = bitmap3;
            bitmap = bitmap2;
            P = obj;
        }
        Bitmap a = C7771uE1.a(c7771uE1, context, bitmap, str2, str, (String) P, this.c0, this.d0, 0.0f, 128);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((a.getWidth() * a.getHeight()) / 4);
            try {
                a.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                bArr = byteArrayOutputStream.toByteArray();
                PZ2.s(byteArrayOutputStream, null);
            } finally {
            }
        } catch (Throwable unused2) {
            bArr = null;
        }
        a.recycle();
        if (decodeByteArray != null) {
            decodeByteArray.recycle();
        }
        if (bArr == null) {
            return null;
        }
        Context context2 = c1438Nv0.a;
        String concat = "quote_".concat(AbstractC1564Pa2.p0(24, str3));
        String p0 = AbstractC1564Pa2.p0(200, str3);
        C6216o02 c6216o02 = this.d0;
        return UG.W(context2, concat, bArr, new C2158Ut0(c6216o02.c, c6216o02.d, p0, c6216o02.b, "poster"));
    }
}
