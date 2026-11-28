package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.AbstractC8013vC1;
import defpackage.C2125Ul;
import defpackage.C2556Yo2;
import defpackage.C4431gs2;
import defpackage.EnumC7763uC1;
import defpackage.RunnableC2622Zf0;
import defpackage.RunnableC4180fs2;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int N = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        C2556Yo2.b(getApplicationContext());
        if (string == null) {
            throw new NullPointerException("Null backendName");
        }
        EnumC7763uC1 b = AbstractC8013vC1.b(i);
        byte[] decode = string2 != null ? Base64.decode(string2, 0) : null;
        C4431gs2 c4431gs2 = C2556Yo2.a().d;
        C2125Ul c2125Ul = new C2125Ul(string, decode, b);
        RunnableC2622Zf0 runnableC2622Zf0 = new RunnableC2622Zf0(8, this, jobParameters);
        c4431gs2.getClass();
        c4431gs2.e.execute(new RunnableC4180fs2(c4431gs2, c2125Ul, i2, runnableC2622Zf0));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
