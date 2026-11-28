package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.concurrent.CancellationException;

/* renamed from: vw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8198vw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C3233c6 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8198vw2(String str, String str2, C3233c6 c3233c6, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, String str3, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = str;
        this.T = str2;
        this.U = c3233c6;
        this.V = context;
        this.W = interfaceC1367Nd1;
        this.X = str3;
        this.Y = c3417cq;
        this.Z = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8198vw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8198vw2(this.S, this.T, this.U, this.V, this.W, this.X, (C3417cq) this.Y, this.Z, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0034, code lost:
    
        if (r13 == null) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        K7 k7 = null;
        Context context = this.V;
        try {
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        if (i == 0) {
            LX2.c(obj);
            str = this.S;
            if (str != null) {
                if (!(!AbstractC2396Xa2.p(str))) {
                    str = null;
                }
            }
            this.R = 1;
            obj = AbstractC1444Nw2.j(this, this.W, context);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                k7 = (K7) obj;
                if (k7 != null) {
                    return c0589Fq2;
                }
                File file = W5.a;
                StringBuilder sb = new StringBuilder("AGENTIC vision probe model=");
                sb.append(this.T);
                sb.append(" sees=");
                boolean z = k7.a;
                AbstractC8452wx2.k(sb, z);
                if (z != this.U.f) {
                    SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                    edit.putBoolean("llm_vision", z);
                    edit.apply();
                    B7.d.a();
                    AbstractC1444Nw2.g(this.Y, context, this.Z);
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        str = (String) obj;
        String str2 = str;
        if (AbstractC2396Xa2.p(str2)) {
            return c0589Fq2;
        }
        LV lv = AbstractC7349sY.b;
        C7948uw2 c7948uw2 = new C7948uw2(this.X, str2, this.T, this.U, null);
        this.R = 2;
        obj = KX2.h(lv, c7948uw2, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        k7 = (K7) obj;
        if (k7 != null) {
        }
    }
}
