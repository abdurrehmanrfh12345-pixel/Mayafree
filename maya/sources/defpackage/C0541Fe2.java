package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: Fe2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0541Fe2 implements T50 {
    public static final /* synthetic */ int X = 0;
    public final Context N;
    public final C3773eF2 O;
    public final C7276sF2 P;
    public final PC1 Q;
    public final C3022bF2 R;
    public final DL S;
    public final ArrayList T;
    public Intent U;
    public InterfaceC0437Ee2 V;
    public final C4275gF2 W;

    static {
        C7363sb1.t("SystemAlarmDispatcher");
    }

    public C0541Fe2(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.N = applicationContext;
        C5954my c5954my = new C5954my(1);
        C3022bF2 l = C3022bF2.l(context);
        this.R = l;
        C7063rP c7063rP = l.j;
        this.S = new DL(applicationContext, c7063rP.c, c5954my);
        this.P = new C7276sF2(c7063rP.f);
        PC1 pc1 = l.n;
        this.Q = pc1;
        C3773eF2 c3773eF2 = l.l;
        this.O = c3773eF2;
        this.W = new C4275gF2(19, pc1, c3773eF2);
        pc1.a(this);
        this.T = new ArrayList();
        this.U = null;
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(Intent intent, int i) {
        C7363sb1 m = C7363sb1.m();
        Objects.toString(intent);
        m.getClass();
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            C7363sb1.m().getClass();
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.T) {
                try {
                    Iterator it = this.T.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.T) {
            try {
                boolean z = !this.T.isEmpty();
                this.T.add(intent);
                if (!z) {
                    c();
                }
            } finally {
            }
        }
    }

    public final void c() {
        b();
        PowerManager.WakeLock a = AbstractC6211nz2.a(this.N, "ProcessCommand");
        try {
            a.acquire();
            this.R.l.a(new RunnableC0333De2(this, 0));
        } finally {
            a.release();
        }
    }

    @Override // defpackage.T50
    public final void d(SE2 se2, boolean z) {
        ExecutorC1143Kz0 executorC1143Kz0 = this.O.d;
        int i = DL.S;
        Intent intent = new Intent(this.N, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        DL.c(intent, se2);
        executorC1143Kz0.execute(new RunnableC5127jf(this, intent, 0, 2));
    }
}
