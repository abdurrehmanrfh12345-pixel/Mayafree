package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Set;
import java.util.zip.Adler32;

/* renamed from: Yz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2598Yz0 {
    public final Context a;
    public final D50 b;
    public final C0566Fl c;

    public C2598Yz0(Context context, D50 d50, C0566Fl c0566Fl) {
        this.a = context;
        this.b = d50;
        this.c = c0566Fl;
    }

    public final void a(C2125Ul c2125Ul, int i, boolean z) {
        Context context = this.a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(c2125Ul.a.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        EnumC7763uC1 enumC7763uC1 = c2125Ul.c;
        adler32.update(allocate.putInt(AbstractC8013vC1.a(enumC7763uC1)).array());
        byte[] bArr = c2125Ul.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        new StringBuilder("Upload for context ").append(c2125Ul);
                        return;
                    }
                }
            }
        }
        SQLiteDatabase c = ((IM1) this.b).c();
        String valueOf = String.valueOf(AbstractC8013vC1.a(enumC7763uC1));
        String str = c2125Ul.a;
        Cursor rawQuery = c.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, valueOf});
        try {
            Long valueOf2 = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf2.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            C0566Fl c0566Fl = this.c;
            builder.setMinimumLatency(c0566Fl.a(enumC7763uC1, longValue, i));
            Set set = ((C0670Gl) c0566Fl.b.get(enumC7763uC1)).c;
            if (set.contains(GO1.N)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(GO1.P)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(GO1.O)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", AbstractC8013vC1.a(enumC7763uC1));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", c2125Ul, Integer.valueOf(value), Long.valueOf(c0566Fl.a(enumC7763uC1, longValue, i)), valueOf2, Integer.valueOf(i));
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }
}
