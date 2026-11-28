package defpackage;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

/* loaded from: classes.dex */
public final class VW extends AY1 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VW(WorkDatabase workDatabase, int i) {
        super(workDatabase);
        this.d = i;
    }

    @Override // defpackage.AY1
    public final String d() {
        switch (this.d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void f(C0747He0 c0747He0, Object obj) {
        int i;
        int i2;
        byte[] byteArray;
        switch (this.d) {
            case 0:
                TW tw = (TW) obj;
                String str = tw.a;
                if (str == null) {
                    c0747He0.B(1);
                } else {
                    c0747He0.q(1, str);
                }
                String str2 = tw.b;
                if (str2 == null) {
                    c0747He0.B(2);
                    return;
                } else {
                    c0747He0.q(2, str2);
                    return;
                }
            case 1:
                C6260oB1 c6260oB1 = (C6260oB1) obj;
                String str3 = c6260oB1.a;
                if (str3 == null) {
                    c0747He0.B(1);
                } else {
                    c0747He0.q(1, str3);
                }
                Long l = c6260oB1.b;
                if (l == null) {
                    c0747He0.B(2);
                    return;
                } else {
                    c0747He0.b0(2, l.longValue());
                    return;
                }
            case 2:
                String str4 = ((C1268Me2) obj).a;
                if (str4 == null) {
                    c0747He0.B(1);
                } else {
                    c0747He0.q(1, str4);
                }
                c0747He0.b0(2, r13.b);
                c0747He0.b0(3, r13.c);
                return;
            case 3:
                C4024fF2 c4024fF2 = (C4024fF2) obj;
                String str5 = c4024fF2.a;
                if (str5 == null) {
                    c0747He0.B(1);
                } else {
                    c0747He0.q(1, str5);
                }
                String str6 = c4024fF2.b;
                if (str6 == null) {
                    c0747He0.B(2);
                    return;
                } else {
                    c0747He0.q(2, str6);
                    return;
                }
            case 4:
                AbstractC8232w42.l(obj);
                throw null;
            case 5:
                C5777mF2 c5777mF2 = (C5777mF2) obj;
                String str7 = c5777mF2.a;
                int i3 = 1;
                if (str7 == null) {
                    c0747He0.B(1);
                } else {
                    c0747He0.q(1, str7);
                }
                c0747He0.b0(2, BU2.t(c5777mF2.b));
                String str8 = c5777mF2.c;
                if (str8 == null) {
                    c0747He0.B(3);
                } else {
                    c0747He0.q(3, str8);
                }
                String str9 = c5777mF2.d;
                if (str9 == null) {
                    c0747He0.B(4);
                } else {
                    c0747He0.q(4, str9);
                }
                byte[] b = C9083zU.b(c5777mF2.e);
                if (b == null) {
                    c0747He0.B(5);
                } else {
                    c0747He0.h0(5, b);
                }
                byte[] b2 = C9083zU.b(c5777mF2.f);
                if (b2 == null) {
                    c0747He0.B(6);
                } else {
                    c0747He0.h0(6, b2);
                }
                c0747He0.b0(7, c5777mF2.g);
                c0747He0.b0(8, c5777mF2.h);
                c0747He0.b0(9, c5777mF2.i);
                c0747He0.b0(10, c5777mF2.k);
                int C = AbstractC8195vw.C(c5777mF2.l);
                if (C == 0) {
                    i = 0;
                } else {
                    if (C != 1) {
                        throw new RuntimeException();
                    }
                    i = 1;
                }
                c0747He0.b0(11, i);
                c0747He0.b0(12, c5777mF2.m);
                c0747He0.b0(13, c5777mF2.n);
                c0747He0.b0(14, c5777mF2.o);
                c0747He0.b0(15, c5777mF2.p);
                c0747He0.b0(16, c5777mF2.q ? 1L : 0L);
                int C2 = AbstractC8195vw.C(c5777mF2.r);
                if (C2 == 0) {
                    i3 = 0;
                } else if (C2 != 1) {
                    throw new RuntimeException();
                }
                c0747He0.b0(17, i3);
                c0747He0.b0(18, c5777mF2.s);
                c0747He0.b0(19, c5777mF2.t);
                c0747He0.b0(20, c5777mF2.u);
                c0747He0.b0(21, c5777mF2.v);
                c0747He0.b0(22, c5777mF2.w);
                IQ iq = c5777mF2.j;
                if (iq == null) {
                    c0747He0.B(23);
                    c0747He0.B(24);
                    c0747He0.B(25);
                    c0747He0.B(26);
                    c0747He0.B(27);
                    c0747He0.B(28);
                    c0747He0.B(29);
                    c0747He0.B(30);
                    return;
                }
                int i4 = iq.a;
                int C3 = AbstractC8195vw.C(i4);
                if (C3 != 0) {
                    i2 = 1;
                    if (C3 != 1) {
                        i2 = 2;
                        if (C3 != 2) {
                            i2 = 3;
                            if (C3 != 3) {
                                i2 = 4;
                                if (C3 != 4) {
                                    if (Build.VERSION.SDK_INT < 30 || i4 != 6) {
                                        throw new IllegalArgumentException("Could not convert " + AT0.s(i4) + " to int");
                                    }
                                    i2 = 5;
                                }
                            }
                        }
                    }
                } else {
                    i2 = 0;
                }
                c0747He0.b0(23, i2);
                c0747He0.b0(24, iq.b ? 1L : 0L);
                c0747He0.b0(25, iq.c ? 1L : 0L);
                c0747He0.b0(26, iq.d ? 1L : 0L);
                c0747He0.b0(27, iq.e ? 1L : 0L);
                c0747He0.b0(28, iq.f);
                c0747He0.b0(29, iq.g);
                Set<HQ> set = iq.h;
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (HQ hq : set) {
                                objectOutputStream.writeUTF(hq.a.toString());
                                objectOutputStream.writeBoolean(hq.b);
                            }
                            PZ2.s(objectOutputStream, null);
                            PZ2.s(byteArrayOutputStream, null);
                            byteArray = byteArrayOutputStream.toByteArray();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                PZ2.s(objectOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            PZ2.s(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                c0747He0.h0(30, byteArray);
                return;
            default:
                C6277oF2 c6277oF2 = (C6277oF2) obj;
                String str10 = c6277oF2.a;
                if (str10 == null) {
                    c0747He0.B(1);
                } else {
                    c0747He0.q(1, str10);
                }
                String str11 = c6277oF2.b;
                if (str11 == null) {
                    c0747He0.B(2);
                    return;
                } else {
                    c0747He0.q(2, str11);
                    return;
                }
        }
    }

    public final void g(Object obj) {
        C0747He0 a = a();
        try {
            f(a, obj);
            a.c();
        } finally {
            e(a);
        }
    }
}
