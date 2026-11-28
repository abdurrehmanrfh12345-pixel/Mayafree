package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.List;

/* renamed from: Zw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2692Zw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C6675pq2 T;
    public final /* synthetic */ C6986r52 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ C6986r52 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2692Zw2(Context context, C6675pq2 c6675pq2, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6986r52 c6986r522, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c6675pq2;
        this.U = c6986r52;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = c6986r522;
        this.Y = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2692Zw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2692Zw2(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            List list = AbstractC8898yk0.a;
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C8648xk0(this.S, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C6899qk0 c6899qk0 = (C6899qk0) obj;
        this.V.setValue(Boolean.FALSE);
        float[] fArr = c6899qk0.a;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C6675pq2 c6675pq2 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        String str = c6899qk0.c;
        if (fArr == null || str != null) {
            interfaceC1367Nd1.setValue(c6675pq2.a(new Object[]{String.valueOf(str)}, R.string.settings_voice_enroll_retry_take));
            return c0589Fq2;
        }
        List list2 = AbstractC8898yk0.a;
        C6986r52 c6986r52 = this.U;
        float b = AbstractC8898yk0.b(SK.e0(fArr, c6986r52));
        if ((!c6986r52.isEmpty()) && b < 0.45f) {
            interfaceC1367Nd1.setValue(c6675pq2.a(new Object[]{String.valueOf((int) (b * 100))}, R.string.settings_voice_enroll_mismatch));
            return c0589Fq2;
        }
        c6986r52.add(fArr);
        float[] fArr2 = c6899qk0.d;
        if (fArr2 != null) {
            this.X.add(fArr2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.Y;
        interfaceC1367Nd12.setValue(Integer.valueOf(AS2.c(interfaceC1367Nd12) + 1));
        interfaceC1367Nd1.setValue(c6675pq2.a(new Object[]{String.format("%.1f", Arrays.copyOf(new Object[]{new Float(c6899qk0.b)}, 1))}, R.string.settings_voice_enroll_take_saved));
        return c0589Fq2;
    }
}
