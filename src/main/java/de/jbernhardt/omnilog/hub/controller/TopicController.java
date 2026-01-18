package de.jbernhardt.omnilog.hub.controller;

import java.util.Optional;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import de.jbernhardt.omnilog.hub.dto.TopicDto;
import de.jbernhardt.omnilog.hub.entity.TopicEntity;
import de.jbernhardt.omnilog.hub.mapper.DtoEntityMapper;
import de.jbernhardt.omnilog.hub.repository.TopicRepository;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping(value = "/api/v1/topic")
public class TopicController {

    private TopicRepository repository;

    @GetMapping
    public String getAll(Model model) {
        Iterable<TopicEntity> all = repository.findAll();
        model.addAttribute("results",
                StreamSupport.stream(all.spliterator(), false).map(r -> DtoEntityMapper.INSTANCE.toTopicDto(r))
                        .toList());
        return "fragments :: search-results";
    }

    @GetMapping("/{id}")
    public String getId(Model model, @PathVariable Long id) {
        Optional<TopicEntity> byId = repository.findById(id);
        if (byId.isPresent()) {
            TopicDto topicDto = DtoEntityMapper.INSTANCE.toTopicDto(byId.get());
            model.addAttribute("result", topicDto);
            return "fragments :: search-results";
        }

        model.addAttribute("result", null);
        return "fragments :: search-results";
    }

}
