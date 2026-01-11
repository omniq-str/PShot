package f0;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
/* renamed from: f0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public @interface InterfaceC0208a {
    boolean deserialize() default true;

    boolean serialize() default true;
}
