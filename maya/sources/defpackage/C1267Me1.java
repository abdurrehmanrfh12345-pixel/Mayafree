package defpackage;

import com.getmaya.android.agentic.ondevice.PcmSink;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Me1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1267Me1 implements PcmSink {
    public final /* synthetic */ InterfaceC0959Jf0 a;

    public /* synthetic */ C1267Me1(InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.a = interfaceC0959Jf0;
    }

    public void a() {
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.a;
        synchronized (AbstractC2731a52.b) {
            try {
                List list = AbstractC2731a52.g;
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                boolean z = false;
                for (Object obj : list) {
                    boolean z2 = true;
                    if (!z && TX2.b(obj, interfaceC0959Jf0)) {
                        z = true;
                        z2 = false;
                    }
                    if (z2) {
                        arrayList.add(obj);
                    }
                }
                AbstractC2731a52.g = arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.getmaya.android.agentic.ondevice.PcmSink
    public boolean onPcm(byte[] bArr, int i) {
        try {
            return ((Boolean) this.a.j(bArr, Integer.valueOf(i))).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
