# Sponsorship Lead Tracker
## A tool to log, and track club sponsorships

**What will the application do**

This application will be able to track sponsorship leads via sponsorship profiles, status tracking, interaction logs and analytics and storing key data. 

Each profile will include a:

- id
- Name 
- Company
- Position
- Industry
- Notes
- Contact
- Stage

You will be able see the outreach progress and filter by stages. At each stage of outreach there will be notes. There will also be a feature to help remind the user about next-steps, follow ups and deliverables. The app will also allow you to store key information and documents pertaining to the sponsorship such as the MOU or invoice. 

The app will also include reporting & analytics in a GUI available and easy to see by third-party users such as the marketing team, data team and other teams interested in only key information. The app will also include a place to store email templates. 

**Who will Use it**

This application will be used by event planners, partnerships directors/managers and the rest of the event team. 

**Why is this project of interest to me?**

I am currently seeking event and club sponsorships and having a hard time tracking information. A lot of the tools we use exist in multiple locations, and I would like to be able to have it all in one easy place to view and track. 

## User Stories

- As a user, I want to be able to add leads to my sponsorship lead tracker.
- As a user, I want to be able to view a list of sponsor leads we are in contact with.
- As a user, I want to be able to add an interaction to a sponsor

- As a user, I want to be able to update the notes regarding an interaction
- As a user, I want to easily view information regarding a sponsor
- As a user, I want to be able to view the interactions I have had with a sponsor

**Persistence**

- As a user, I want to be able to save my lead tracker to file
- As a user, I want to be able to be given the option to lead my lead tracker from file

**Instructions for End User**

- You can start by either creating a new lead tracker with a new name or loading the existing one from file as prompted at the start of the application. 
- You can add a sponsor the the lead tracker by clicking add sponsor, which will display the sponsor to the right of the panel. 
- You can generate the first required action related to the user story "adding multiple sponsors to my Lead Tracker" by clicking filter and selecting which field to filter by to show a filtered list of sponsors.
- You can generate the second required action related to the user story "adding multiple sponsors to my Lead Tracker" by clicking details and then adding an interaction to a sponsor as prompted, which you can the edit later on by clicking edit notes. 
- You can locate my visual component by clicking View Industry Chart in the control panel to the left
- You can save the state of my application by clicking Save in the control panel to the left
- You can reload the state of my application by clicking Load from file as prompted when you startup the application. 

**Phase 4: Task 3**

At the start of this course, I had little idea of what good programming design really entailed. I knew how to make small applications and, after lots of debugging and problem-solving, they eventually worked. It worked in the meantime but this approach was not scalable, nor was it efficient. This was very clearly reflected in my commit history since I had to simplify and improve my design heavily at the beginning weeks of creating this project. Nevertheless, I perservered and completed this fully functioning lead tracker application, and I feel much more confident to make bigger and even better applications using the techniques I have learned in this course. 

Despite all of this, there are still 2 refactoring changes I would make to further improve the readability of my code. First, I would refactor all of the UI panels to extend a super class with built-in setup methods to reduce code repitition. This would also serve to improve "cohesiveness" in the sense that all of the designs would function the same and look the same at a high level. Second, I would improve cohesion by creating an observer class that improves communication between the UI and model. With these changes, I believe my code would become more scalable, and easier to understand from an outside perspective.