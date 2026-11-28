package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/* renamed from: h81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4497h81 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ ZoneId P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4497h81(ZoneId zoneId, int i) {
        super(1);
        this.O = i;
        this.P = zoneId;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        ZoneId zoneId = this.P;
        switch (this.O) {
            case 0:
                long longValue = ((Number) obj).longValue();
                DateTimeFormatter dateTimeFormatter = AbstractC7783uH1.a;
                return Instant.ofEpochMilli(longValue).atZone(zoneId).toLocalDate().format(AbstractC7783uH1.a);
            case 1:
                long longValue2 = ((Number) obj).longValue();
                DateTimeFormatter dateTimeFormatter2 = AbstractC7783uH1.a;
                return Instant.ofEpochMilli(longValue2).atZone(zoneId).toLocalDate().format(AbstractC7783uH1.a);
            default:
                long longValue3 = ((Number) obj).longValue();
                DateTimeFormatter dateTimeFormatter3 = AbstractC7783uH1.a;
                return Instant.ofEpochMilli(longValue3).atZone(zoneId).toLocalDate().format(AbstractC7783uH1.a);
        }
    }
}
