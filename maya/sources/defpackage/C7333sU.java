package defpackage;

import android.database.Cursor;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* renamed from: sU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7333sU extends Filter {
    public InterfaceC7083rU a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((ViewOnClickListenerC2088Ub2) this.a).c((Cursor) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        String charSequence2;
        Cursor cursor;
        ViewOnClickListenerC2088Ub2 viewOnClickListenerC2088Ub2 = (ViewOnClickListenerC2088Ub2) this.a;
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            viewOnClickListenerC2088Ub2.getClass();
            charSequence2 = charSequence.toString();
        }
        SearchView searchView = viewOnClickListenerC2088Ub2.X;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursor = viewOnClickListenerC2088Ub2.g(viewOnClickListenerC2088Ub2.Y, charSequence2);
            } catch (RuntimeException unused) {
            }
            if (cursor != null) {
                cursor.getCount();
                Filter.FilterResults filterResults = new Filter.FilterResults();
                if (cursor == null) {
                    filterResults.count = cursor.getCount();
                    filterResults.values = cursor;
                } else {
                    filterResults.count = 0;
                    filterResults.values = null;
                }
                return filterResults;
            }
        }
        cursor = null;
        Filter.FilterResults filterResults2 = new Filter.FilterResults();
        if (cursor == null) {
        }
        return filterResults2;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        InterfaceC7083rU interfaceC7083rU = this.a;
        Cursor cursor = ((AbstractC4834iU) interfaceC7083rU).P;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((ViewOnClickListenerC2088Ub2) interfaceC7083rU).b((Cursor) obj);
    }
}
