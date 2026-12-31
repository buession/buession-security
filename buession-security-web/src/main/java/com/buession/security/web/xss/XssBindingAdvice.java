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
package com.buession.security.web.xss;

import com.buession.security.web.xss.annotation.XssFilter;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.InitBinder;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Set;

/**
 *
 *
 * @author Yong.Teng
 * @since 6.0.0
 */
@ControllerAdvice
public class XssBindingAdvice {

	@InitBinder
	public void initBinder(WebDataBinder binder) {
		Object target = binder.getTarget();
		if(target == null){
			return;
		}

		registerEditors(binder, target.getClass(), "");
	}

	private void registerEditors(WebDataBinder binder, Class<?> clazz, String prefix) {
		if(clazz == null || clazz == Object.class || clazz.isEnum() || clazz.isPrimitive() ||
				clazz.getName().startsWith("java.")){
			return;
		}

		ReflectionUtils.doWithFields(clazz, field->{
			String property = prefix + field.getName();
			Class<?> type = field.getType();

			// String 字段 + 注解 -> 注册 editor
			if(String.class.equals(type)){
				XssFilter annotation = field.getAnnotation(XssFilter.class);
				if(annotation != null && annotation.enabled()){
					XssPropertyEditor editor = new XssPropertyEditor(annotation.policy());
					binder.registerCustomEditor(String.class, property, editor);
					// 集合/数组元素路径通配
					binder.registerCustomEditor(String.class, property + "[*]", editor);
				}
			}

			// 嵌套自定义对象：递归
			if(type.isPrimitive() == false && type.isArray() == false && type.isEnum() == false &&
					type.getName().startsWith("java.") == false){
				registerEditors(binder, type, property + ".");
			}

			// List/Set 泛型元素为自定义对象：递归
			if(List.class.isAssignableFrom(type) || Set.class.isAssignableFrom(type)){
				Class<?> generic = getGenericElementType(field);
				if(generic != null){
					registerEditors(binder, generic, property + "[].");
				}
			}
		});
	}

	private static Class<?> getGenericElementType(final Field field) {
		Type gType = field.getGenericType();
		if(gType instanceof ParameterizedType pt){
			Type arg = pt.getActualTypeArguments()[0];
			if(arg instanceof Class<?> c && c.getName().startsWith("java.") == false){
				return c;
			}
		}

		return null;
	}

}
