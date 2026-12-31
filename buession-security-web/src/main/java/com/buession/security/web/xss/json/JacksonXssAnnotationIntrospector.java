/*
 * Licensed to the Apache Software Foundation (ASF) under one or more contributor license agreements.
 * See the NOTICE file distributed with this work for additional information regarding copyright ownership.
 * The ASF licenses this file to you under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is
 * distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and limitations under the License.
 *
 * =========================================================================================================
 *
 * This software consists of voluntary contributions made by many individuals on behalf of the
 * Apache Software Foundation. For more information on the Apache Software Foundation, please see
 * <http://www.apache.org/>.
 *
 * +-------------------------------------------------------------------------------------------------------+
 * | License: http://www.apache.org/licenses/LICENSE-2.0.txt 										       |
 * | Author: Yong.Teng <webmaster@buession.com> 													       |
 * | Copyright @ 2013-2026 Buession.com Inc.														       |
 * +-------------------------------------------------------------------------------------------------------+
 */
package com.buession.security.web.xss.json;

import com.buession.security.web.xss.annotation.XssFilter;
import tools.jackson.databind.cfg.MapperConfig;
import tools.jackson.databind.introspect.Annotated;
import tools.jackson.databind.introspect.JacksonAnnotationIntrospector;

/**
 *
 *
 * @author Yong.Teng
 * @since 6.0.0
 */
@Deprecated
public class JacksonXssAnnotationIntrospector extends JacksonAnnotationIntrospector {

	@Override
	public Object findDeserializer(MapperConfig<?> config, Annotated annotated) {
		XssFilter xssFilter = _findAnnotation(annotated, XssFilter.class);
		if(xssFilter != null && xssFilter.enabled()
				&& String.class.equals(annotated.getType().getRawClass())){
			return new JacksonXssStringDeserializer(xssFilter.policy());
		}

		return super.findDeserializer(config, annotated);
	}

}
