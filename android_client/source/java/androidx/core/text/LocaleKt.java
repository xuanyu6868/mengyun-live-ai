package androidx.core.text;

import android.text.TextUtils;
import com.taobao.weex.common.WXConfig;
import com.taobao.weex.p023ui.module.WXDomModule;
import java.util.Locale;
import kotlin.Metadata;

/* compiled from: Locale.kt */
@Metadata(m3275d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m3276d2 = {WXConfig.layoutDirection, "", "Ljava/util/Locale;", WXDomModule.GET_COMPONENT_DIRECTION, "(Ljava/util/Locale;)I", "core-ktx_release"}, m3277k = 2, m3278mv = {1, 8, 0}, m3280xi = 48)
/* loaded from: classes.dex */
public final class LocaleKt {
    public static final int getLayoutDirection(Locale locale) {
        return TextUtils.getLayoutDirectionFromLocale(locale);
    }
}
