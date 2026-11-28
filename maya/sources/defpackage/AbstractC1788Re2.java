package defpackage;

import android.app.job.JobParameters;
import android.net.Uri;

/* renamed from: Re2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1788Re2 {
    public static String[] a(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentAuthorities();
    }

    public static Uri[] b(JobParameters jobParameters) {
        return jobParameters.getTriggeredContentUris();
    }
}
