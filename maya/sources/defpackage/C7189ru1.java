package defpackage;

import android.app.usage.StorageStatsManager;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: ru1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7189ru1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7939uu1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7189ru1(C7939uu1 c7939uu1, CS cs) {
        super(2, cs);
        this.S = c7939uu1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7189ru1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7189ru1 c7189ru1 = new C7189ru1(this.S, cs);
        c7189ru1.R = obj;
        return c7189ru1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object rk12;
        LX2.c(obj);
        try {
            StorageStatsManager storageStatsManager = (StorageStatsManager) this.S.a.getSystemService(StorageStatsManager.class);
            UUID uuid = StorageManager.UUID_DEFAULT;
            rk1 = new C1727Qp1(new Long(storageStatsManager.getFreeBytes(uuid)), new Long(storageStatsManager.getTotalBytes(uuid)));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) rk1;
        if (c1727Qp1 == null) {
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                rk12 = new C1727Qp1(new Long(statFs.getAvailableBytes()), new Long(statFs.getTotalBytes()));
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            c1727Qp1 = (C1727Qp1) (rk12 instanceof RK1 ? null : rk12);
        }
        if (c1727Qp1 != null) {
            Number number = (Number) c1727Qp1.O;
            if (number.longValue() > 0) {
                long longValue = ((Number) c1727Qp1.N).longValue();
                long longValue2 = number.longValue();
                long m = BU2.m(longValue, 0L, longValue2);
                String m2 = AbstractC5894mj.m(AbstractC8195vw.o("Phone me ", S03.b(m), " khali hai, kul ", S03.b(longValue2), " me se ("), (int) (((longValue2 - m) * 100) / longValue2), "% bhara hai).");
                if (m * 10 < longValue2) {
                    m2 = AbstractC5894mj.j(m2, " Jagah kam hai - badi videos, WhatsApp media ya na chalne wale apps hatane se jagah banegi.");
                }
                return AbstractC8195vw.s("success", "message", m2, true);
            }
        }
        JSONObject s = AbstractC8195vw.s("success", "message", "Phone ki storage ka hisaab nahi mil paya.", false);
        if (AbstractC2396Xa2.p("blocked_by_os")) {
            return s;
        }
        s.put("_reason", "blocked_by_os");
        return s;
    }
}
