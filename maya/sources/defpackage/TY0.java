package defpackage;

import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.InputStream;
import java.util.Set;

/* loaded from: classes.dex */
public final class TY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ Uri T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TY0(MayaForegroundService mayaForegroundService, Uri uri, String str, String str2, boolean z, boolean z2, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = uri;
        this.U = str;
        this.V = str2;
        this.W = z;
        this.X = z2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new TY0(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        byte[] bArr;
        String str;
        Object c5748m81;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                InputStream openInputStream = this.S.getContentResolver().openInputStream(this.T);
                if (openInputStream != null) {
                    try {
                        byte[] r0 = MayaForegroundService.r0(this.S, openInputStream, 15728641);
                        PZ2.s(openInputStream, null);
                        bArr = r0;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            PZ2.s(openInputStream, th);
                            throw th2;
                        }
                    }
                } else {
                    bArr = null;
                }
                if (bArr != null && bArr.length != 0) {
                    if (bArr.length > 15728640) {
                        c5748m81 = new C5748m81("file too big");
                        return c5748m81;
                    }
                    Set set = N71.c;
                    AbstractC6209nz0.g(this.S.getApplicationContext(), this.U, this.V, bArr);
                    if (this.W) {
                        str = "application/pdf";
                    } else if (this.X) {
                        str = this.V;
                        if (AbstractC2396Xa2.p(str)) {
                            str = "image/jpeg";
                        }
                    } else {
                        str = this.V;
                    }
                    String str2 = str;
                    N71 n71 = new N71(this.S.getApplicationContext());
                    String str3 = this.U;
                    InterfaceC1063Kf0 interfaceC1063Kf0 = this.S.R3;
                    this.R = 1;
                    obj = n71.a(str3, str2, bArr, "", interfaceC1063Kf0, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return null;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            c5748m81 = (AbstractC5998n81) obj;
            return c5748m81;
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            return new C5748m81("file too big");
        }
    }
}
