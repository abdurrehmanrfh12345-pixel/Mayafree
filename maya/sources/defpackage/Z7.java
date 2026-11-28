package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class Z7 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ Z7(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                return ((InterfaceC0439Ef0) this.b).a();
            default:
                WorkDatabase workDatabase = (WorkDatabase) ((C4804iM1) this.b).O;
                Long m = workDatabase.m().m("next_alarm_manager_id");
                int longValue = m != null ? (int) m.longValue() : 0;
                workDatabase.m().q(new C6260oB1("next_alarm_manager_id", Long.valueOf(longValue != Integer.MAX_VALUE ? longValue + 1 : 0)));
                return Integer.valueOf(longValue);
        }
    }
}
