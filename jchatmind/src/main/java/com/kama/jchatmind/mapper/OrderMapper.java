package com.kama.jchatmind.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface OrderMapper {

    String selectRecentOrdersByUserId(@Param("userId") String userId);
}