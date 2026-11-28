package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: fn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4157fn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4157fn(C6675pq2 c6675pq2, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c6675pq2;
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4157fn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4157fn(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C3906en c3906en = new C3906en(this.T, null);
            this.R = 1;
            obj = KX2.h(lv, c3906en, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C5417ko2 c5417ko2 = (C5417ko2) obj;
        String str = c5417ko2.c;
        if (str == null) {
            str = this.S.a(new Object[]{String.valueOf(c5417ko2.b)}, R.string.settings_voice_awareness_dumped);
        }
        this.U.setValue(str);
        return C0589Fq2.a;
    }
}
