/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.convert;

import org.junit.jupiter.api.Test;
import walkingkooka.Cast;
import walkingkooka.Either;

import java.nio.file.Path;

public final class ConverterTextToPathTest extends ConverterTextToTestCase<ConverterTextToPath<ConverterContext>, Path> {

    @Test
    public void testConvertNullToPathFails() {
        this.convertFails(
            null,
            Path.class
        );
    }

    @Test
    public void testConvertPathToPath() {
        this.convertAndCheck(
            Path.of("file1.txt"),
            Path.class
        );
    }

    @Test
    public void testConvertStringToPath() {
        final String text = "/temp/file1.txt";

        // cant use convertAndCheck because ConvertTextTo only performs exact type equality.
        this.checkEquals(
            Path.of(text),
            ConverterTextToPath.instance()
                .convertOrFail(
                    text,
                    Path.class,
                    this.createContext()
                )
        );
    }

    @Override
    public ConverterTextToPath<ConverterContext> createConverter() {
        return ConverterTextToPath.instance();
    }

    @Override
    public ConverterContext createContext() {
        return new FakeConverterContext() {

            @Override
            public boolean canConvert(final Object value,
                                      final Class<?> type) {
                return this.converter.canConvert(
                    value,
                    type,
                    this
                );
            }

            @Override
            public <T> Either<T, String> convert(final Object value,
                                                 final Class<T> target) {
                return this.converter.convert(
                    value,
                    target,
                    this
                );
            }

            private final Converter<ConverterContext> converter = Converters.characterOrCharSequenceOrHasTextOrStringToCharacterOrCharSequenceOrString();
        };
    }

    // toString.........................................................................................................

    @Test
    public void testToString() {
        this.toStringAndCheck(
            this.createConverter(),
            "TEXT to Path"
        );
    }

    // class............................................................................................................

    @Override
    public Class<ConverterTextToPath<ConverterContext>> type() {
        return Cast.to(ConverterTextToPath.class);
    }
}
