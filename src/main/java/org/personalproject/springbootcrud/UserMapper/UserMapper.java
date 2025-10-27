package org.personalproject.springbootcrud.UserMapper;

import org.personalproject.springbootcrud.dto.UserDto;
import org.personalproject.springbootcrud.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

//Manual Mapping
    public UserDto mapToDto(User user) {
        if(user == null) {
            return null;
        }
        return new UserDto(
                user.getId(),
                user.getFname(),
                user.getLname(),
                user.getAddress(),
                user.getContact(),
                user.getAge(),
                user.getEmail()
        );
    }

    public User mapToEntity(UserDto userDto) {
        if (userDto == null){
            return null;
        }
        return new User(
                userDto.getId(),
                userDto.getFname(),
                userDto.getLname(),
                userDto.getAddress(),
                userDto.getContact(),
                userDto.getAge(),
                userDto.getEmail()
        );
    }
}
