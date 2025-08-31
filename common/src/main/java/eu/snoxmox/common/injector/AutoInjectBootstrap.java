package eu.snoxmox.common.injector;
import net.bytebuddy.agent.ByteBuddyAgent;
import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.matcher.ElementMatchers;

import static net.bytebuddy.matcher.ElementMatchers.*;

public final class AutoInjectBootstrap {
    public static void init() {
        ByteBuddyAgent.install();
        new AgentBuilder.Default()
                .ignore(nameStartsWith("java.")
                        .or(nameStartsWith("sun."))
                        .or(nameStartsWith("jdk."))
                        .or(nameStartsWith("net.bytebuddy.")))
                    .or(nameStartsWith("eu.snoxmox.common.injector"))
                .type(nameStartsWith("eu.snoxmox"))
                .transform((b, t, cl, m, pd) ->
                        b.visit(Advice.to(ConstructorAdvice.class).on(ElementMatchers.isConstructor()))
                )
                .installOnByteBuddyAgent();
    }

    public static class ConstructorAdvice {
        @Advice.OnMethodExit
        static void exit(@Advice.This Object self) {
            InjectorManager m = InjectorContext.MANAGER;
            try {
                m.injectInto(self);
            } catch (Throwable ignored) {}
        }
    }

    private AutoInjectBootstrap() {}
}