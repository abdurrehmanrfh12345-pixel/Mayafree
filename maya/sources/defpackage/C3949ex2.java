package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: ex2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3949ex2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C6986r52 U;
    public final /* synthetic */ C6675pq2 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ List X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3949ex2(Context context, String str, C6986r52 c6986r52, C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, List list, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = str;
        this.U = c6986r52;
        this.V = c6675pq2;
        this.W = interfaceC1367Nd1;
        this.X = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3949ex2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3949ex2(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object h;
        C1392Nj2 c1392Nj2;
        C1392Nj2 c1392Nj22;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            List list = AbstractC8898yk0.a;
            this.R = 1;
            h = KX2.h(AbstractC7349sY.b, new C8398wk0(4, null, this.S, this.T), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            h = obj;
        }
        C8148vk0 c8148vk0 = (C8148vk0) h;
        this.W.setValue(Boolean.FALSE);
        C1860Rw2 c1860Rw2 = c8148vk0.a;
        c8148vk0.getClass();
        C6675pq2 c6675pq2 = this.V;
        if (c1860Rw2 == null) {
            String str = c8148vk0.c;
            c1392Nj22 = new C1392Nj2((String) null, 0.0f, c8148vk0.b, str == null ? c6675pq2.a(new Object[0], R.string.settings_voice_guardian_fail) : str, (String) null, 48);
        } else {
            if (c1860Rw2.d) {
                c1392Nj2 = new C1392Nj2(c1860Rw2.a, c1860Rw2.c, c8148vk0.b, (String) null, c1860Rw2.g, (String) null);
            } else {
                String str2 = c1860Rw2.f;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = c6675pq2.a(new Object[0], R.string.settings_voice_guardian_unknown);
                }
                c1392Nj2 = new C1392Nj2(str2, c1860Rw2.c, c8148vk0.b, "not recognized", (String) null, 16);
            }
            c1392Nj22 = c1392Nj2;
        }
        C6986r52 c6986r52 = this.U;
        c6986r52.add(0, c1392Nj22);
        while (c6986r52.size() > 8) {
            c6986r52.remove(TK.l(c6986r52));
        }
        return C0589Fq2.a;
    }
}
