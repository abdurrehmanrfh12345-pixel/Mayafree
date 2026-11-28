package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import defpackage.AbstractC1788Re2;
import defpackage.AbstractC1892Se2;
import defpackage.AbstractC1996Te2;
import defpackage.C3022bF2;
import defpackage.C4275gF2;
import defpackage.C5954my;
import defpackage.C7363sb1;
import defpackage.C92;
import defpackage.PC1;
import defpackage.SE2;
import defpackage.T50;
import defpackage.WW;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements T50 {
    public static final /* synthetic */ int R = 0;
    public C3022bF2 N;
    public final HashMap O = new HashMap();
    public final C5954my P = new C5954my(1);
    public C4275gF2 Q;

    static {
        C7363sb1.t("SystemJobService");
    }

    public static SE2 a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new SE2(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.T50
    public final void d(SE2 se2, boolean z) {
        JobParameters jobParameters;
        C7363sb1 m = C7363sb1.m();
        String str = se2.a;
        m.getClass();
        synchronized (this.O) {
            jobParameters = (JobParameters) this.O.remove(se2);
        }
        this.P.c(se2);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            C3022bF2 l = C3022bF2.l(getApplicationContext());
            this.N = l;
            PC1 pc1 = l.n;
            this.Q = new C4275gF2(19, pc1, l.l);
            pc1.a(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            C7363sb1.m().getClass();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C3022bF2 c3022bF2 = this.N;
        if (c3022bF2 != null) {
            c3022bF2.n.f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.N == null) {
            C7363sb1.m().getClass();
            jobFinished(jobParameters, true);
            return false;
        }
        SE2 a = a(jobParameters);
        if (a == null) {
            C7363sb1.m().getClass();
            return false;
        }
        synchronized (this.O) {
            try {
                if (this.O.containsKey(a)) {
                    C7363sb1 m = C7363sb1.m();
                    a.toString();
                    m.getClass();
                    return false;
                }
                C7363sb1 m2 = C7363sb1.m();
                a.toString();
                m2.getClass();
                this.O.put(a, jobParameters);
                int i = Build.VERSION.SDK_INT;
                WW ww = new WW(20);
                if (AbstractC1788Re2.b(jobParameters) != null) {
                    ww.P = Arrays.asList(AbstractC1788Re2.b(jobParameters));
                }
                if (AbstractC1788Re2.a(jobParameters) != null) {
                    ww.O = Arrays.asList(AbstractC1788Re2.a(jobParameters));
                }
                if (i >= 28) {
                    AbstractC1892Se2.a(jobParameters);
                }
                this.Q.n(this.P.e(a), ww);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        if (this.N == null) {
            C7363sb1.m().getClass();
            return true;
        }
        SE2 a = a(jobParameters);
        if (a == null) {
            C7363sb1.m().getClass();
            return false;
        }
        C7363sb1 m = C7363sb1.m();
        a.toString();
        m.getClass();
        synchronized (this.O) {
            this.O.remove(a);
        }
        C92 c = this.P.c(a);
        if (c != null) {
            this.Q.p(c, Build.VERSION.SDK_INT >= 31 ? AbstractC1996Te2.a(jobParameters) : -512);
        }
        PC1 pc1 = this.N.n;
        String str = a.a;
        synchronized (pc1.k) {
            contains = pc1.i.contains(str);
        }
        return !contains;
    }
}
