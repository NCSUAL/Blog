package com.blog.firstresult_maxresults;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.annotation.Commit;
import org.springframework.test.context.ActiveProfiles;

import com.blog.firstresult_maxresults.config.Config;
import com.blog.firstresult_maxresults.domain.Child;
import com.blog.firstresult_maxresults.domain.Parent;
import com.blog.firstresult_maxresults.repository.ParentRepository;

import lombok.extern.slf4j.Slf4j;

@ActiveProfiles("test")
@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@TestInstance(Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Import(Config.class)
@Slf4j
public class ParentRepositoryTest {

    @Autowired
    ParentRepository parentRepository;

    @Nested
    class TestCase{

        static class SaveChildAndParentProvider implements ArgumentsProvider{
            @Override
            public Stream<? extends Arguments> provideArguments(ExtensionContext context) throws Exception {
                return Stream.of(
                    Arguments.of(
                       IntStream.range(1, 101)
                                .mapToObj(index -> Child.builder().name("child " + index).age(index).build())
                                .collect(Collectors.toList()),
                      
                        Parent.builder().name("parent").age(40).build()
                    )
                );
            }
        }

    }

    @DisplayName("엔티티 저장 테스트")
    @Commit
    @ParameterizedTest
    @ArgumentsSource(TestCase.SaveChildAndParentProvider.class)
    @Order(Integer.MIN_VALUE)
    public void 엔티티_저장_테스트(List<Child> childs, Parent parent){
        parent.getChilds().addAll(childs);

        parentRepository.save(parent);
    }

    @DisplayName("페이징 조회 테스트")
    @Test
    @Order(0)
    public void 페이징_조회_테스트(){
        PageRequest pageRequest = PageRequest.of(0, 10);

        parentRepository.findAllBy(pageRequest); 
    }

    @DisplayName("해결 방법1 테스트")
    @Test
    @Order(1)
    public void 해결_방법1_테스트(){
        PageRequest pageRequest = PageRequest.of(0, 10);

        parentRepository.findAllBySolve1(pageRequest); 
    }

    @DisplayName("해결 방법2 테스트")
    @Test
    @Order(2)
    public void 해결_방법2_테스트(){
        PageRequest pageRequest = PageRequest.of(0, 10);

        parentRepository.findAllBySolve2(pageRequest); 
    }

    @DisplayName("해결 방법3 테스트")
    @Test
    @Order(3)
    public void 해결_방법3_테스트(){
        PageRequest pageRequest = PageRequest.of(0, 10);

        parentRepository.findAllBySolve3(pageRequest); 
    }

    @DisplayName("해결 방법4 테스트")
    @Test
    @Order(4)
    public void 해결_방법4_테스트(){
        PageRequest pageRequest = PageRequest.of(0, 10);

        Page<Parent> pageParents = parentRepository.findAll(pageRequest); 
        List<Parent> parents = pageParents.getContent();

        //자식 조회
        System.out.println(parents);
        
    }
}
