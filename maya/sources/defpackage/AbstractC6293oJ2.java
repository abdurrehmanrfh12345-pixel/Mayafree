package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.scheduled.TaskAlarmReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.List;
import java.util.Map;

/* renamed from: oJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6293oJ2 {
    public static final QW a = new QW(1.0f, 1.0f);

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x018e: INVOKE (r28v0 ?? I:TO), (r0v29 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 ??, still in use, count: 1, list:
          (r0v29 ?? I:java.lang.Object) from 0x018e: INVOKE (r28v0 ?? I:TO), (r0v29 ?? I:java.lang.Object) VIRTUAL call: TO.l0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static void b(Context context, C8811yO1 c8811yO1, long j) {
        boolean canScheduleExactAlarms;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        long j2 = Reader.READ_DONE;
        long j3 = c8811yO1.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (j3 % j2), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j3), 201326592);
        try {
            alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, PendingIntent.getActivity(context, 31, new Intent(context, (Class<?>) MainActivity.class), 201326592)), broadcast);
        } catch (SecurityException | RuntimeException unused) {
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
                    if (!canScheduleExactAlarms) {
                        alarmManager.setAndAllowWhileIdle(0, j, broadcast);
                    }
                }
                alarmManager.setExactAndAllowWhileIdle(0, j, broadcast);
            } catch (SecurityException unused2) {
                alarmManager.setAndAllowWhileIdle(0, j, broadcast);
            }
        }
    }

    public static C8811yO1 c(long j, Context context) {
        C9061zO1 c9061zO1;
        C5061jO1 c5061jO1;
        C9061zO1 w = C9061zO1.e.w(context);
        C8811yO1 c = w.c(j);
        if (c == null || !c.m) {
            return null;
        }
        Map map = AbstractC8311wO1.a;
        long currentTimeMillis = System.currentTimeMillis();
        boolean b = c.b();
        long j2 = c.d;
        if (b) {
            c9061zO1 = w;
            Long a2 = AbstractC8311wO1.a(c.d, c.e, Math.max(currentTimeMillis, j2));
            c5061jO1 = new C5061jO1(C8811yO1.a(c, 0L, a2.longValue(), 0L, 0, null, j2, 0L, 0L, false, false, 29175), j2, a2);
        } else {
            c9061zO1 = w;
            c5061jO1 = new C5061jO1(C8811yO1.a(c, 0L, 0L, 0L, 0, null, j2, 0L, 0L, false, false, 29183), j2, null);
        }
        C5061jO1 c5061jO12 = c5061jO1;
        C8811yO1 c8811yO1 = c5061jO12.a;
        c9061zO1.e(c8811yO1);
        Long l = c5061jO12.c;
        if (l != null) {
            b(context, c8811yO1, l.longValue());
        }
        return c8811yO1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x014c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0133 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(Context context) {
        List<C8811yO1> q0;
        int i;
        C8811yO1 c8811yO1;
        int i2;
        C6312oO1 c6312oO1;
        Object obj;
        long j;
        C8811yO1 c8811yO12;
        C9061zO1 w = C9061zO1.e.w(context);
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (w.b) {
            q0 = SK.q0(w.d());
        }
        for (C8811yO1 c8811yO13 : q0) {
            Map map = AbstractC8311wO1.a;
            if (c8811yO13.m) {
                long j2 = c8811yO13.j;
                if (j2 <= 0 || c8811yO13.k <= 0) {
                    if (j2 <= 0 || currentTimeMillis - j2 <= 1800000) {
                        i = 2;
                        c8811yO1 = c8811yO13;
                    } else {
                        int i3 = c8811yO13.l > 0 ? 1 : 2;
                        if (c8811yO13.b()) {
                            i = 2;
                            c8811yO1 = C8811yO1.a(c8811yO13, 0L, 0L, 0L, 0, "missed: time pe chal nahi paaya", 0L, 0L, 0L, false, false, 29951);
                        } else {
                            c6312oO1 = new C6312oO1(c8811yO13, "missed: time pe chal nahi paaya", i3);
                            obj = c6312oO1;
                        }
                    }
                    i2 = 1;
                } else if (c8811yO13.b()) {
                    i = 2;
                    i2 = 3;
                    c8811yO1 = C8811yO1.a(c8811yO13, 0L, 0L, 0L, 0, "interrupted: shuru hua tha, poora hua ya nahi pata nahi", 0L, 0L, 0L, false, false, 28927);
                } else {
                    obj = new C6312oO1(c8811yO13, "interrupted: shuru hua tha, poora hua ya nahi pata nahi", 3);
                }
                if (c8811yO1.b()) {
                    long j3 = c8811yO1.d;
                    if (j3 > currentTimeMillis) {
                        j = 0;
                        c8811yO12 = c8811yO13;
                        obj = new C5562lO1(i2, j3, c8811yO1);
                    } else {
                        j = 0;
                        c8811yO12 = c8811yO13;
                        long longValue = AbstractC8311wO1.a(j3, c8811yO1.e, currentTimeMillis).longValue();
                        obj = new C5562lO1(i2, longValue, C8811yO1.a(c8811yO1, 0L, longValue, 0L, 0, null, 0L, 0L, 0L, false, false, 32759));
                    }
                    if (!(obj instanceof C5562lO1)) {
                        C5562lO1 c5562lO1 = (C5562lO1) obj;
                        w.e(c5562lO1.a);
                        long j4 = c5562lO1.b;
                        if (j4 > j) {
                            b(context, c5562lO1.a, j4);
                        }
                        e(context, c8811yO12, c5562lO1.c);
                    } else if (obj instanceof C5812mO1) {
                        File file = W5.a;
                        long j5 = c8811yO12.a;
                        String str = c8811yO12.b.N;
                        long j6 = (currentTimeMillis - c8811yO12.d) / 1000;
                        StringBuilder m = AbstractC8195vw.m("TASK late id=", j5, " kind=", str);
                        m.append(" late_s=");
                        m.append(j6);
                        m.append(" -> firing now");
                        W5.c(m.toString());
                        b(context, ((C5812mO1) obj).a, 5000 + currentTimeMillis);
                    } else if (obj instanceof C6312oO1) {
                        C6312oO1 c6312oO12 = (C6312oO1) obj;
                        w.e(C8811yO1.a(c6312oO12.a, 0L, 0L, 0L, 0, c6312oO12.b, 0L, 0L, 0L, false, false, 26879));
                        long j7 = c8811yO12.a;
                        try {
                            ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j7 % Reader.READ_DONE), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j7), 201326592));
                        } catch (Throwable unused) {
                        }
                        File file2 = W5.a;
                        long j8 = c8811yO12.a;
                        String str2 = c8811yO12.b.N;
                        String str3 = c6312oO12.b;
                        AbstractC8195vw.z(AbstractC8195vw.m("TASK retired id=", j8, " kind=", str2), " outcome=", AbstractC1564Pa2.l0(str3, ':', str3));
                        e(context, c8811yO12, c6312oO12.c);
                    } else {
                        obj.equals(C6062nO1.a);
                    }
                } else if (c8811yO1.j > 0) {
                    obj = new C5562lO1(i2, 0L, c8811yO1);
                } else {
                    long j9 = c8811yO1.d;
                    if (j9 > currentTimeMillis) {
                        obj = new C5562lO1(i2, j9, c8811yO1);
                    } else if (currentTimeMillis - j9 <= 1800000) {
                        obj = new C5812mO1(c8811yO1);
                    } else {
                        c6312oO1 = new C6312oO1(c8811yO1, "missed: phone band tha ya app ruki thi", i);
                        obj = c6312oO1;
                    }
                }
            } else {
                obj = C6062nO1.a;
            }
            j = 0;
            c8811yO12 = c8811yO13;
            if (!(obj instanceof C5562lO1)) {
            }
        }
    }

    public static void e(Context context, C8811yO1 c8811yO1, int i) {
        if (c8811yO1.b != EnumC8561xO1.P) {
            return;
        }
        int C = AbstractC8195vw.C(i);
        if (C != 1) {
            if (C != 2) {
                return;
            }
            AbstractC8292wJ2.e(context, c8811yO1.a, AbstractC8320wQ2.h(context, R.string.system_task_interrupted_title, new Object[0]), AbstractC8320wQ2.h(context, R.string.system_task_interrupted_text, AbstractC8292wJ2.f(c8811yO1)), false);
            return;
        }
        String f = AbstractC8292wJ2.f(c8811yO1);
        long j = c8811yO1.j;
        Long valueOf = Long.valueOf(j);
        if (j <= 0) {
            valueOf = null;
        }
        AbstractC8292wJ2.e(context, c8811yO1.a, AbstractC8320wQ2.h(context, R.string.system_task_missed_title, new Object[0]), AbstractC8320wQ2.h(context, R.string.system_task_missed_text, f, AbstractC8292wJ2.a(valueOf != null ? valueOf.longValue() : c8811yO1.d)), false);
    }
}
