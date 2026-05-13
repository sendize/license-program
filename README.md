# General

* Index is handled by QuizCtrl, should be main? QuizCtrl in web-app not the quiz module. Business-logic on controller files. (generalization: a lot of things do not belong to the module they are placed)

* .svgs/pictures in base static folder (should be in a separate folder? It dirties project view with a long list for the static folder)

* "Partner" unused, for future or codex automation?



# Quiz  
* ALL quizzes loaded in memory on start-up, maybe prefer lazy-loading?
* Hashed ID is loaded separately ? should be loaded in the same code as loading the questions?



# Ad/SM tracking

* Current setup for ad/medial tracking is only listening for URL hits and sends nothing else, which is very susceptible to break when URL changes. Meta and Tiktok support explicit event tracking (via js) that can include custom data. (https://developers.facebook.com/docs/meta-pixel/implementation/conversion-tracking/ under Tracking Standard Events) (tiktok probably has it too, can't view option – not an admin) 

 

 
