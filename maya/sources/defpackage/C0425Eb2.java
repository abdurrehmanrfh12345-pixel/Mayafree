package defpackage;

import com.getmaya.android.R;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Eb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0425Eb2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4363gb2 S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ C6675pq2 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0425Eb2(C4363gb2 c4363gb2, IW1 iw1, C6675pq2 c6675pq2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = c4363gb2;
        this.T = iw1;
        this.U = c6675pq2;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0425Eb2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0425Eb2(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Map map;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C4363gb2 c4363gb2 = this.S;
        if (i == 0) {
            LX2.c(obj);
            C9114zb2 c9114zb2 = new C9114zb2(this.T.g(), Collections.singletonList(c4363gb2));
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C7864ub2(c4363gb2, c9114zb2, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C6115nb2 c6115nb2 = (C6115nb2) obj;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.V;
        Map map2 = (Map) interfaceC1367Nd1.getValue();
        String str = c4363gb2.a;
        Boolean valueOf = Boolean.valueOf(c6115nb2.a);
        boolean z = c6115nb2.a;
        C6675pq2 c6675pq2 = this.U;
        String str2 = c6115nb2.c;
        C1727Qp1 c1727Qp1 = new C1727Qp1(valueOf, z ? c6675pq2.a(new Object[]{c6115nb2.b, str2}, R.string.settings_voice_subagents_works) : c6675pq2.a(new Object[]{str2}, R.string.settings_voice_subagents_failed));
        if (map2.isEmpty()) {
            map = Collections.singletonMap(str, c1727Qp1);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(str, c1727Qp1);
            map = linkedHashMap;
        }
        interfaceC1367Nd1.setValue(map);
        this.W.setValue(null);
        return C0589Fq2.a;
    }
}
