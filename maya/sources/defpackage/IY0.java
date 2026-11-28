package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class IY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ ContentResolver U;
    public final /* synthetic */ Uri V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C1147La0 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ MayaForegroundService a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IY0(boolean z, boolean z2, ContentResolver contentResolver, Uri uri, String str, C1147La0 c1147La0, String str2, String str3, MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = z;
        this.T = z2;
        this.U = contentResolver;
        this.V = uri;
        this.W = str;
        this.X = c1147La0;
        this.Y = str2;
        this.Z = str3;
        this.a0 = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new IY0(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InputStream openInputStream;
        byte[] bArr;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i != 0) {
                if (i == 1) {
                    LX2.c(obj);
                    return (AbstractC0523Fa0) obj;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return (AbstractC0523Fa0) obj;
            }
            LX2.c(obj);
            C1147La0 c1147La0 = this.X;
            MayaForegroundService mayaForegroundService = this.a0;
            Uri uri = this.V;
            ContentResolver contentResolver = this.U;
            boolean z = this.S;
            String str2 = null;
            if (!z && !this.T) {
                openInputStream = contentResolver.openInputStream(uri);
                if (openInputStream != null) {
                    try {
                        byte[] r0 = MayaForegroundService.r0(mayaForegroundService, openInputStream, 480000);
                        PZ2.s(openInputStream, null);
                        str2 = new String(r0, GC.a);
                    } finally {
                    }
                }
                if (str2 == null) {
                    str2 = "";
                }
                if (AbstractC2396Xa2.p(str2)) {
                    return new C0315Da0("File khaali lag rahi hai.");
                }
                String str3 = this.Y;
                String p0 = AbstractC1564Pa2.p0(120000, str2);
                String str4 = this.Z;
                this.R = 2;
                c1147La0.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C0627Ga0(c1147La0, p0, str3, null, str4, "text/plain", null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                return (AbstractC0523Fa0) obj;
            }
            openInputStream = contentResolver.openInputStream(uri);
            if (openInputStream != null) {
                try {
                    byte[] r02 = MayaForegroundService.r0(mayaForegroundService, openInputStream, 15728641);
                    PZ2.s(openInputStream, null);
                    bArr = r02;
                } finally {
                }
            } else {
                bArr = null;
            }
            if (z) {
                str = "application/pdf";
            } else {
                str = this.W;
                if (AbstractC2396Xa2.p(str)) {
                    str = "image/jpeg";
                }
            }
            String str5 = str;
            if (bArr != null && bArr.length != 0) {
                if (bArr.length > 15728640) {
                    return new C0315Da0("File badi hai (~" + (bArr.length / 1048576) + " MB) — 15 MB tak ki bhejo.");
                }
                String str6 = this.Y;
                String str7 = this.Z;
                this.R = 1;
                c1147La0.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C0627Ga0(c1147La0, null, str6, bArr, str7, str5, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                return (AbstractC0523Fa0) obj;
            }
            return new C0315Da0("File khul nahi paayi.");
        } catch (Exception e) {
            return new C0315Da0(AbstractC5894mj.s("File read error: ", e.getMessage()));
        } catch (OutOfMemoryError unused) {
            return new C0315Da0("File itni badi hai ki phone me khul nahi paayi.");
        }
    }
}
