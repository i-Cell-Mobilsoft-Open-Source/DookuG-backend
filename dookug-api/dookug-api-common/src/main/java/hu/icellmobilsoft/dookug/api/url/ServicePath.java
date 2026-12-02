/*-
 * #%L
 * DookuG
 * %%
 * Copyright (C) 2023 - 2024 i-Cell Mobilsoft Zrt.
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */
package hu.icellmobilsoft.dookug.api.url;

import hu.icellmobilsoft.coffee.dto.url.BaseServicePath;

/**
 * Project specific rest services path container
 * 
 * @author tamas.cserhati
 * @since 0.6.0
 */
public class ServicePath extends BaseServicePath {

    /**
     * Protected constructor to prevent instantiation
     */
    protected ServicePath() {
    }

    /**
     * {@value #TEST}
     */
    public static final String TEST = "/test";

    /**
     * {@value #DOCUMENT}
     */
    public static final String DOCUMENT = "/dookug/document";

    /**
     * {@value #TEST_DOCUMENT}
     */
    public static final String TEST_DOCUMENT = TEST + DOCUMENT;

    /**
     * {@value #STORED_TEMPLATE}
     */
    public static final String STORED_TEMPLATE = "/storedTemplate";

    /**
     * {@value #STORED_TEMPLATE}
     */
    public static final String STORED_TEMPLATE_GROUP = "/storedTemplateGroup";

    /**
     * {@value #METADATA}
     */
    public static final String METADATA = "/metadata";

    /**
     * {@value #METADATA_QUERY}
     */
    public static final String METADATA_QUERY = METADATA + QUERY;

    /**
     * Query parameter name for compressed content indication
     */
    public static final String PARAM_RESPONSE_CONTENT_GZIPPED = "responseContentGzipped";

}
