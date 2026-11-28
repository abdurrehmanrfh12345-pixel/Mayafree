package defpackage;

import android.content.Context;
import android.net.Uri;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: Qn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1717Qn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Uri T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC7329sT X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1717Qn(Context context, Uri uri, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, AS as, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = uri;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = as;
        this.Y = interfaceC1367Nd14;
        this.Z = interfaceC1367Nd15;
        this.a0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1717Qn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        return new C1717Qn(this.S, this.T, this.U, this.V, this.W, (AS) this.X, interfaceC1367Nd1, this.Z, this.a0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        Context context = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                LV lv = AbstractC7349sY.b;
                C0652Gg1 c0652Gg1 = C0652Gg1.O;
                lv.getClass();
                InterfaceC5580lT c = AbstractC6588pV.c(lv, c0652Gg1);
                C1613Pn c1613Pn = new C1613Pn(context, this.T, null);
                this.R = 1;
                obj = KX2.h(c, c1613Pn, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            Object obj2 = ((SK1) obj).N;
            interfaceC1367Nd1.setValue(null);
            if (obj2 instanceof RK1) {
                obj2 = null;
            }
            AbstractC0886In abstractC0886In = (AbstractC0886In) obj2;
            boolean z = abstractC0886In instanceof C0782Hn;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.V;
            if (z) {
                VU2.b(interfaceC1367Nd13, false);
                C0990Jn c0990Jn = ((C0782Hn) abstractC0886In).a;
                String format = c0990Jn.d > 0 ? new SimpleDateFormat("d MMM yyyy", Locale.getDefault()).format(new Date(c0990Jn.d)) : null;
                int i2 = c0990Jn.a;
                String valueOf = String.valueOf(i2);
                int i3 = c0990Jn.b;
                String valueOf2 = String.valueOf(i3);
                int i4 = c0990Jn.c;
                String valueOf3 = String.valueOf(i4);
                interfaceC1367Nd12.setValue(((i2 + i3) + i4 != 0 || format == null) ? (i2 + i3) + i4 == 0 ? AbstractC8320wQ2.h(context, R.string.settings_safety_backup_nothing_new, new Object[0]) : format != null ? AbstractC8320wQ2.h(context, R.string.settings_safety_backup_restored_from, format, valueOf, valueOf2, valueOf3) : AbstractC8320wQ2.h(context, R.string.settings_safety_backup_restored, valueOf, valueOf2, valueOf3) : AbstractC8320wQ2.h(context, R.string.settings_safety_backup_nothing_new_from, format));
                KX2.d(this.X, null, 0, new C1925Sn(null, this.Y, this.Z, this.a0, context), 3);
            } else if (abstractC0886In instanceof C0678Gn) {
                VU2.b(interfaceC1367Nd13, true);
                interfaceC1367Nd12.setValue(((C0678Gn) abstractC0886In).a);
            } else if (abstractC0886In == null) {
                VU2.b(interfaceC1367Nd13, true);
                interfaceC1367Nd12.setValue(AbstractC8320wQ2.h(context, R.string.settings_safety_backup_restore_failed, new Object[0]));
            }
            return C0589Fq2.a;
        } catch (Throwable th) {
            interfaceC1367Nd1.setValue(null);
            throw th;
        }
    }
}
