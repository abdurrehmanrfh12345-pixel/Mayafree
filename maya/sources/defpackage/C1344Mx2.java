package defpackage;

import android.media.AudioDeviceInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* renamed from: Mx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1344Mx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1552Ox2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1344Mx2(C1552Ox2 c1552Ox2, CS cs) {
        super(2, cs);
        this.T = c1552Ox2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1344Mx2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1344Mx2 c1344Mx2 = new C1344Mx2(this.T, cs);
        c1344Mx2.S = obj;
        return c1344Mx2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
    
        if (r5 != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a A[Catch: Exception -> 0x0021, TRY_ENTER, TryCatch #0 {Exception -> 0x0021, blocks: (B:7:0x003e, B:10:0x004a, B:11:0x0069, B:13:0x006f, B:15:0x0082, B:17:0x0088, B:18:0x0097, B:21:0x00bd, B:30:0x009e, B:34:0x00a4, B:37:0x00ab, B:41:0x00b3, B:47:0x00cb, B:53:0x00f8), top: B:6:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:7:0x003e, B:10:0x004a, B:11:0x0069, B:13:0x006f, B:15:0x0082, B:17:0x0088, B:18:0x0097, B:21:0x00bd, B:30:0x009e, B:34:0x00a4, B:37:0x00ab, B:41:0x00b3, B:47:0x00cb, B:53:0x00f8), top: B:6:0x003e }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0031 -> B:5:0x0034). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        AudioDeviceInfo communicationDevice;
        List availableCommunicationDevices;
        EnumC3389cj enumC3389cj;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
            C1552Ox2 c1552Ox2 = this.T;
            long[] jArr = C1552Ox2.U2;
            c1552Ox2.E2 = c1552Ox2.y();
            int i2 = Build.VERSION.SDK_INT;
            EnumC3389cj enumC3389cj2 = EnumC3389cj.P;
            EnumC3389cj enumC3389cj3 = EnumC3389cj.Q;
            EnumC3389cj enumC3389cj4 = EnumC3389cj.N;
            if (i2 < 31) {
                communicationDevice = this.T.M.getCommunicationDevice();
                availableCommunicationDevices = this.T.M.getAvailableCommunicationDevices();
                ArrayList arrayList = new ArrayList(UK.t(availableCommunicationDevices, 10));
                Iterator it = availableCommunicationDevices.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Integer(((AudioDeviceInfo) it.next()).getType()));
                }
                C3139bj i3 = C1552Ox2.i(arrayList);
                if (communicationDevice != null) {
                    int type = communicationDevice.getType();
                    this.T.getClass();
                    enumC3389cj = C1552Ox2.F(type);
                } else {
                    enumC3389cj = null;
                }
                boolean z = this.T.l;
                if (enumC3389cj != null) {
                    if (i3.a) {
                        enumC3389cj2 = enumC3389cj4;
                    } else if (i3.b) {
                        enumC3389cj2 = EnumC3389cj.O;
                    } else {
                        boolean z2 = i3.d;
                        if (z) {
                        }
                        if (!i3.c && z2) {
                            enumC3389cj2 = enumC3389cj3;
                        }
                    }
                }
                boolean z3 = this.T.l;
                Objects.toString(enumC3389cj);
                this.T.j0();
            } else {
                boolean isSpeakerphoneOn = this.T.M.isSpeakerphoneOn();
                boolean isBluetoothScoOn = this.T.M.isBluetoothScoOn();
                EnumC3389cj enumC3389cj5 = !this.T.t() ? this.T.l ? enumC3389cj3 : enumC3389cj2 : enumC3389cj4;
                if (isBluetoothScoOn) {
                    enumC3389cj2 = enumC3389cj4;
                } else if (!isSpeakerphoneOn) {
                    enumC3389cj2 = enumC3389cj3;
                }
                if (enumC3389cj2 != enumC3389cj5) {
                    this.T.j0();
                }
            }
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                this.S = interfaceC7329sT;
                this.R = 1;
                if (AbstractC4040fJ2.d(2000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                C1552Ox2 c1552Ox22 = this.T;
                long[] jArr2 = C1552Ox2.U2;
                c1552Ox22.E2 = c1552Ox22.y();
                int i22 = Build.VERSION.SDK_INT;
                EnumC3389cj enumC3389cj22 = EnumC3389cj.P;
                EnumC3389cj enumC3389cj32 = EnumC3389cj.Q;
                EnumC3389cj enumC3389cj42 = EnumC3389cj.N;
                if (i22 < 31) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
