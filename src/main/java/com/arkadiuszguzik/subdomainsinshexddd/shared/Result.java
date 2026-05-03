package com.arkadiuszguzik.subdomainsinshexddd.shared;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

public sealed interface Result<F, S> permits Result.Success, Result.Failure {

    final class Success<F, S> implements Result<F, S> {

        private final S success;

        Success(S success) {
            this.success = success;
        }

        @Override
        public boolean success() {
            return true;
        }

        @Override
        public boolean failure() {
            return false;
        }

        @Override
        public S getSuccess() {
            return success;
        }
    }

    final class Failure<F, S> implements Result<F, S> {

        private final F failure;

        Failure(F failure) {
            this.failure = failure;
        }

        @Override
        public F getFailure() {
            return failure;
        }

        @Override
        public boolean success() {
            return false;
        }

        @Override
        public boolean failure() {
            return true;
        }
    }

    default <R> Result<F, R> map(Function<? super S, ? extends R> mapper) {
        if (success()) {
            return new Success<>(mapper.apply(getSuccess()));
        } else {
            return new Failure<>(getFailure());
        }
    }

    default <L> Result<L, S> mapFailure(Function<? super F, ? extends L> mapper) {
        if (success()) {
            return new Success<>(getSuccess());
        } else {
            return new Failure<>(mapper.apply(getFailure()));
        }
    }

    default Result<F, S> peekSuccess(Consumer<? super S> successConsumer) {
        if (success()) {
            successConsumer.accept(getSuccess());
        }
        return this;
    }

    default <U> U fold(Function<? super F, ? extends U> failureMapper, Function<? super S, ? extends U> successMapper) {
        Objects.requireNonNull(failureMapper, "failureMapper is null");
        Objects.requireNonNull(successMapper, "successMapper is null");
        if (success()) {
            return successMapper.apply(getSuccess());
        } else {
            return failureMapper.apply(getFailure());
        }
    }

    default <X extends Throwable> S getSuccessOrThrow(Function<F, X> exceptionMapper) throws X {
        if (failure()) {
            throw exceptionMapper.apply(getFailure());
        }
        return getSuccess();
    }

    default boolean success() {
        throw new IllegalStateException();
    }

    static <F, S> Result<F, S> success(S value) {
        return new Success<>(value);
    }

    default boolean failure() {
        throw new IllegalStateException();
    }

    static <F, S> Result<F, S> failure(F value) {
        return new Failure<>(value);
    }

    default S getSuccess() {
        throw new IllegalStateException();
    }

    default F getFailure() {
        throw new IllegalStateException();
    }

}
