package org.example.projectbackend.service;

import org.example.projectbackend.entity.items.ItemTemplate;
import org.example.projectbackend.repository.ItemTemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ItemTemplateService {
    ItemTemplateRepository itemTemplateRepository;

    public ItemTemplateService(ItemTemplateRepository itemTemplateRepository) {
        this.itemTemplateRepository = itemTemplateRepository;
    }

    public ItemTemplate getItemByName(String name) {
        return itemTemplateRepository.getItemTemplateByName(name);
    }
}
