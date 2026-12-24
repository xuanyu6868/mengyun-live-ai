package kotlin.reflect.jvm.internal.impl.p048km;

import com.taobao.weex.p022el.parse.Operators;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Nodes.kt */
/* loaded from: classes2.dex */
public abstract class KmClassifier {
    public /* synthetic */ KmClassifier(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private KmClassifier() {
    }

    /* compiled from: Nodes.kt */
    public static final class Class extends KmClassifier {
        private final String name;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Class) && Intrinsics.areEqual(this.name, ((Class) obj).name);
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public String toString() {
            return "Class(name=" + this.name + Operators.BRACKET_END;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Class(String name) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* compiled from: Nodes.kt */
    public static final class TypeParameter extends KmClassifier {

        /* renamed from: id */
        private final int f2961id;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TypeParameter) && this.f2961id == ((TypeParameter) obj).f2961id;
        }

        public int hashCode() {
            return this.f2961id;
        }

        public String toString() {
            return "TypeParameter(id=" + this.f2961id + Operators.BRACKET_END;
        }

        public TypeParameter(int i) {
            super(null);
            this.f2961id = i;
        }

        public final int getId() {
            return this.f2961id;
        }
    }

    /* compiled from: Nodes.kt */
    public static final class TypeAlias extends KmClassifier {
        private final String name;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TypeAlias) && Intrinsics.areEqual(this.name, ((TypeAlias) obj).name);
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        public String toString() {
            return "TypeAlias(name=" + this.name + Operators.BRACKET_END;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypeAlias(String name) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public final String getName() {
            return this.name;
        }
    }
}
